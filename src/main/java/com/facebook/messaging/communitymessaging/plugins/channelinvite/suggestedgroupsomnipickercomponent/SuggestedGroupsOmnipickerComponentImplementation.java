package com.facebook.messaging.communitymessaging.plugins.channelinvite.suggestedgroupsomnipickercomponent;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.communitymessaging.DirectInvitePresetModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.omnipicker.plugins.interfaces.secondaryomnipickercomponent.SecondaryOmnipickerComponentExtras;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass572;
import p000X.C0C4;
import p000X.C1083656w;
import p000X.C113415Tr;
import p000X.C113425Ts;
import p000X.C18N;
import p000X.C26D;
import p000X.C26T;
import p000X.C26u;
import p000X.C271818c;
import p000X.C41681s6;
import p000X.C51162Od;
import p000X.C51182Of;
import p000X.C58G;
import p000X.C58H;
import p000X.CLR;
import p000X.DRH;
import p000X.EnumC1083756x;

/* loaded from: classes6.dex */
public final class SuggestedGroupsOmnipickerComponentImplementation {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C41681s6 A03;
    public CLR A04;
    public ThreadKey A05;
    public ThreadSummary A06;
    public MigColorScheme A07;
    public ParcelableSecondaryData A08;
    public ImmutableList A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;

    public final C26T A00() {
        C26u c26uA00;
        SecondaryOmnipickerComponentExtras secondaryOmnipickerComponentExtras;
        Map map;
        boolean zA1K = this.A05.A1K();
        if (this.A09 != null) {
            C41681s6 c41681s6 = this.A03;
            c26uA00 = C26D.A01(c41681s6, null, 0);
            C113425Ts c113425TsA05 = C113415Tr.A05(c41681s6);
            c113425TsA05.A2S(AbstractC165607oQ.A09(c41681s6).getString(zA1K ? 2132033028 : 2132033662));
            c113425TsA05.A2R(this.A07);
            c26uA00.A2P(c113425TsA05.A2N());
            FbUserSession fbUserSession = this.A02;
            C271818c c271818cA00 = C271818c.A00(16782);
            C41681s6 c41681s62 = this.A03;
            C26u c26uA01 = C26D.A01(c41681s62, null, 0);
            ParcelableSecondaryData parcelableSecondaryData = this.A08;
            Boolean bool = (parcelableSecondaryData == null || (secondaryOmnipickerComponentExtras = (SecondaryOmnipickerComponentExtras) ParcelableSecondaryData.A01(parcelableSecondaryData, SecondaryOmnipickerComponentExtras.class, null)) == null || (map = secondaryOmnipickerComponentExtras.A00) == null) ? null : (Boolean) map.get("SUGGESTED_GROUP");
            ImmutableList immutableList = this.A09;
            if (immutableList != null && bool != null) {
                Iterator<E> it = immutableList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    int i2 = i + 1;
                    DirectInvitePresetModel directInvitePresetModel = (DirectInvitePresetModel) it.next();
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(directInvitePresetModel.A03);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    Uri uriA042 = null;
                    try {
                        uriA042 = C0C4.A04(directInvitePresetModel.A07);
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                    }
                    ImmutableList immutableListA0d = C18N.A0d(AbstractC93734aB.A1E(new Uri[]{uriA04, uriA042}));
                    C58H c58hA05 = C58G.A05(c41681s62);
                    C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                    MigColorScheme migColorScheme = this.A07;
                    c1083656wA0c.A05(migColorScheme);
                    boolean zBooleanValue = bool.booleanValue();
                    c1083656wA0c.A0C = zBooleanValue;
                    c1083656wA0c.A04(EnumC1083756x.MEDIUM);
                    c1083656wA0c.A08(directInvitePresetModel.A08);
                    c1083656wA0c.A07(directInvitePresetModel.A02);
                    AnonymousClass572 anonymousClass572 = new AnonymousClass572();
                    C51162Od c51162Od = new C51162Od();
                    c51162Od.A06 = immutableListA0d;
                    c51162Od.A03 = (C51182Of) c271818cA00.get();
                    anonymousClass572.A03(c51162Od.A00());
                    anonymousClass572.A04 = zBooleanValue;
                    anonymousClass572.A02(migColorScheme);
                    c1083656wA0c.A03 = anonymousClass572.A00();
                    c26uA01.A2P(AbstractC22360AkL.A0Y(c58hA05, new DRH(i, 3, fbUserSession, directInvitePresetModel, this), c1083656wA0c));
                    i = i2;
                }
            }
            AbstractC22352AkD.A1G(c26uA01, c26uA00);
        } else {
            c26uA00 = C26D.A00(this.A03);
        }
        return c26uA00.A00;
    }
}
