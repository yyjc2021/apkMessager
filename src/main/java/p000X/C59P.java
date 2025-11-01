package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.59P */
/* loaded from: classes4.dex */
public final class C59P implements InterfaceC163577kg {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;

    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C59Q c59q = (C59Q) interfaceC163557ke;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c59q, 2);
        C28216DQo c28216DQo = new C28216DQo(c59q);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0Y(1.0f);
        anonymousClass273A01.A0q(100.0f);
        int i = c59q.A00;
        int i2 = c59q.A01;
        List list = c59q.A05;
        int iMin = Math.min(i2, list.size() - i);
        InterfaceC76673fl interfaceC76673fl = this.A01.A00.A00;
        AbstractC188088tg abstractC188088tg = (AbstractC188088tg) C1C7.A03(interfaceC76673fl, fbUserSession, 66092);
        C1727985d c1727985d = (C1727985d) C1C7.A03(interfaceC76673fl, fbUserSession, 67618);
        int i3 = i + iMin;
        for (int i4 = i; i4 < i3; i4++) {
            int i5 = i4 - i;
            FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
            SharedMedia sharedMedia = (SharedMedia) list.get(i4);
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) list);
            C24750yX.A0C(immutableListCopyOf);
            C182088hX c182088hX = (C182088hX) C273418w.A0D(this.A02);
            list.get(i4);
            boolean zA02 = c182088hX.A02(c59q.A03);
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61672qw.A00(C61672qw.A00(null, C0RG.A00, 33.333332f, 0), C0RG.A01, 100.0f, 0);
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(3.0d);
            int i6 = 1;
            if (i5 != zA0Q) {
                i6 = 2;
                if (i5 != 2) {
                    i6 = 0;
                }
            }
            long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(i6);
            int i7 = 2;
            if (i5 != 0) {
                i7 = 1;
                if (i5 != zA0Q) {
                    i7 = 0;
                }
            }
            C29X c29xA002 = C61682qx.A00(C61682qx.A00(C61682qx.A00(c29xA00, C0RG.A09, 0, jDoubleToRawLongBits2), C0RG.A0B, 0, Double.doubleToRawLongBits(i7)), C0RG.A0D, 0, jDoubleToRawLongBits);
            Boolean boolValueOf = Boolean.valueOf(zA02);
            C24750yX.A0G(fbUserSessionA09, zA0Q ? 1 : 0);
            C24750yX.A0G(sharedMedia, 2);
            C25093BqM c25093BqM = new C25093BqM();
            c25093BqM.A00 = fbUserSessionA09;
            c25093BqM.A03 = sharedMedia;
            c25093BqM.A08 = immutableListCopyOf;
            c25093BqM.A04 = c28216DQo;
            c25093BqM.A01 = null;
            c25093BqM.A07 = boolValueOf;
            c25093BqM.A05 = c1727985d;
            c25093BqM.A06 = abstractC188088tg;
            c25093BqM.A02 = c29xA002;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            anonymousClass273A01.A2P(c25093BqM);
        }
        while (iMin < 3) {
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A0q(33.333332f);
            c26uA01.A0V(1.0f);
            c26uA01.A0r(3.0f);
            int i8 = 1;
            if (iMin != zA0Q) {
                i8 = 2;
                if (iMin != 2) {
                    i8 = 0;
                }
            }
            c26uA01.A0w(i8);
            int i9 = 2;
            if (iMin != 0) {
                i9 = 1;
                if (iMin != zA0Q) {
                    i9 = 0;
                }
            }
            c26uA01.A0t(i9);
            anonymousClass273A01.A2P(c26uA01.A00);
            iMin++;
        }
        return anonymousClass273A01.A00;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C59Q.class;
    }
}
