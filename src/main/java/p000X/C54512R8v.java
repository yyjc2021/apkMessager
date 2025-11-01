package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import redex.C$StoreFenceHelper;

/* renamed from: X.R8v, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54512R8v implements InterfaceC163857lA {
    public String A00;
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final /* synthetic */ C3Iq A03;

    public C54512R8v(FbUserSession fbUserSession, ThreadKey threadKey, C3Iq c3Iq) {
        this.A03 = c3Iq;
        this.A01 = fbUserSession;
        this.A02 = threadKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0017  */
    @Override // p000X.InterfaceC163857lA
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB Cpm(C41681s6 c41681s6, P17 p17, Boolean bool) {
        if (p17 != null) {
            if (!p17.A08) {
                return new C479929i();
            }
            if (this.A00 == null) {
                String str = p17.A05;
                this.A00 = str;
                if (str != null) {
                    Integer num = p17.A04;
                    Integer num2 = p17.A03;
                    if (p17.A07 && num != null && num2 != null) {
                        C52794PtU c52794PtU = (C52794PtU) this.A03.A0D.getValue();
                        Integer num3 = p17.A02;
                        int iIntValue = num.intValue();
                        int iIntValue2 = num2.intValue();
                        EnumC52199Pfh enumC52199Pfh = EnumC52199Pfh.A03;
                        c52794PtU.A02 = enumC52199Pfh;
                        C53900QiG.A01(enumC52199Pfh, c52794PtU.A03, num3, iIntValue, iIntValue2);
                    } else if (p17.A06) {
                        C52794PtU c52794PtU2 = (C52794PtU) this.A03.A0D.getValue();
                        Integer num4 = p17.A02;
                        if (c52794PtU2.A07) {
                            EnumC52199Pfh enumC52199Pfh2 = EnumC52199Pfh.A04;
                            c52794PtU2.A02 = enumC52199Pfh2;
                            if (num == null || num2 == null) {
                                c52794PtU2.A03.A03(enumC52199Pfh2);
                            } else {
                                C53900QiG.A01(enumC52199Pfh2, c52794PtU2.A03, num4, num.intValue(), num2.intValue());
                            }
                        }
                        this.A00 = null;
                    }
                }
            }
        }
        String strValueOf = String.valueOf(this.A02.A0x());
        FbUserSession fbUserSession = this.A01;
        C3Iq c3Iq = this.A03;
        AbstractC90674Kz abstractC90674Kz = c3Iq.A04;
        C273418w.A0G(c3Iq.A05);
        float fAkJ = (float) ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37165477294703256L);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        L9D l9d = new L9D(c41681s6, this, c3Iq, strValueOf, 3);
        BtA btA = new BtA();
        btA.A01 = fbUserSession;
        btA.A02 = abstractC90674Kz;
        btA.A00 = fAkJ;
        btA.A04 = zBooleanValue;
        btA.A03 = l9d;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return btA;
    }

    @Override // p000X.InterfaceC163857lA
    public /* bridge */ /* synthetic */ C1GB Cq1(C41681s6 c41681s6, Object obj) {
        return Cpm(c41681s6, new P17(null, null, null, null, null, this.A02.A02, false, false, false), (Boolean) obj);
    }
}
