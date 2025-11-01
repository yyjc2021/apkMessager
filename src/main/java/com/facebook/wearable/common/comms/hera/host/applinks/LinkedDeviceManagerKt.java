package com.facebook.wearable.common.comms.hera.host.applinks;

import kotlin.enums.EnumEntries;
import p000X.AbstractC18130li;
import p000X.C24750yX;
import p000X.C40354JAx;
import p000X.EnumC39954Ixb;
import p000X.JI3;

/* loaded from: classes8.dex */
public abstract class LinkedDeviceManagerKt {
    public static final EnumC39954Ixb getDeviceType(C40354JAx c40354JAx) {
        C24750yX.A0G(c40354JAx, 0);
        String str = c40354JAx.A0A;
        if (str != null && !AbstractC18130li.A0Q(str)) {
            EnumEntries enumEntries = EnumC39954Ixb.A00;
            EnumC39954Ixb enumC39954IxbA00 = JI3.A00(str);
            if (enumC39954IxbA00 != EnumC39954Ixb.A0A) {
                return enumC39954IxbA00;
            }
        }
        String str2 = c40354JAx.A05;
        if (str2 == null) {
            return null;
        }
        EnumEntries enumEntries2 = EnumC39954Ixb.A00;
        return JI3.A00(str2);
    }
}
