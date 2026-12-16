/*
 * Copyright (C) 2026 The Scout Authors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.android.settings.scout;

import android.content.Context;
import android.os.SystemProperties;

import com.android.settings.R;

/**
 * Same contract as Launcher3's {@code com.android.quickstep.ScoutTaku}.
 *
 * <p>lineage_scout_taku sets {@code ro.scout.taku=true} when {@code SCOUT_TAKU=true},
 * or overlays {@code config_scout_taku}. Stock lineage_scout leaves both unset.
 */
public final class ScoutTaku {
    public static final String PROPERTY = "ro.scout.taku";

    private ScoutTaku() {}

    public static boolean enabled(Context context) {
        if (SystemProperties.getBoolean(PROPERTY, false)) {
            return true;
        }
        return context.getResources().getBoolean(R.bool.config_scout_taku);
    }
}
