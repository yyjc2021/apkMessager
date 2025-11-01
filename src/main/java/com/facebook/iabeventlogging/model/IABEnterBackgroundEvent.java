package com.facebook.iabeventlogging.model;

import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.privacy.zone.api.ZonedValue;
import com.facebook.privacy.zone.policy.ZonePolicy;
import java.util.ArrayList;
import p000X.MJe;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class IABEnterBackgroundEvent extends IABExitBaseEvent {
    public IABEnterBackgroundEvent(IabCommonTrait iabCommonTrait, ZonedValue zonedValue, Long l, String str, String str2, ArrayList arrayList, int i, int i2, int i3, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, boolean z) {
        super(MJe.A0A, str, j, j2);
        this.A0G = "IABEnterBackgroundEvent";
        this.A05 = j3;
        ((IABExitBaseEvent) this).A03 = j4;
        this.A04 = j5;
        this.A0C = j6;
        this.A0B = j7;
        this.A0I = arrayList;
        this.A0E = zonedValue == null ? new ZonedValue(ZonePolicy.A03, "") : zonedValue;
        this.A0A = j8;
        this.A06 = j9;
        this.A07 = j10;
        this.A08 = j11;
        this.A09 = j12;
        ((IABExitBaseEvent) this).A00 = i;
        this.A0H = str2;
        this.A0F = l;
        ((IABExitBaseEvent) this).A01 = i2;
        this.A0J = z;
        ((IABExitBaseEvent) this).A02 = i3;
        this.A0D = iabCommonTrait;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
