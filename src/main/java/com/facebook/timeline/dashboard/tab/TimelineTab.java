package com.facebook.timeline.dashboard.tab;

import android.os.Parcelable;
import com.facebook.navigation.tabbar.state.TabTag;
import com.facebook.orca.R;
import kotlin.enums.EnumEntries;
import p000X.C24750yX;
import p000X.C33651cP;
import p000X.C51248OoS;
import p000X.EnumC96134em;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class TimelineTab extends TabTag {
    public static final TimelineTab A00 = new TimelineTab();
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(52);

    public TimelineTab() {
        String str = C33651cP.A0v;
        C24750yX.A0G(str, 2);
        this.A07 = str;
        this.A00 = 8;
        this.A06 = "profile";
        this.A02 = 6488078;
        this.A03 = 6488078;
        this.A01 = 2132033858;
        this.A04 = R.id._name_removed__res_0x7f0b1700;
        this.A05 = 190055527696468L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        EnumEntries enumEntries = EnumC96134em.A01;
    }
}
