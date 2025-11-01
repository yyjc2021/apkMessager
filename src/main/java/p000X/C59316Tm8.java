package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.zero.sdk.fb4a.ZeroSDKServiceProvider;

/* renamed from: X.Tm8, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59316Tm8 implements U8a {
    public TDL A00;

    @Override // p000X.U8a
    public /* bridge */ /* synthetic */ void BnR(U8U u8u, Object obj) {
        if (obj instanceof C56649SNg) {
            TDL tdl = this.A00;
            InterfaceC78003jp interfaceC78003jp = ((ZeroSDKServiceProvider) tdl.A02.get()).A00;
            FbUserSession fbUserSessionA01 = C1BN.A01();
            tdl.A03.get();
            boolean zA01 = C30451Nw.A01(fbUserSessionA01);
            String strA00 = AbstractC44809L6o.A00(581);
            if (!zA01 || interfaceC78003jp == null || !((C58412TDu) interfaceC78003jp.getState()).A0A) {
                ((C49Y) tdl.A01.get()).Cur(AnonymousClass001.A08(C18M.A00(21)).putExtra("zero_token_request_reason", strA00));
                return;
            }
            C0M4 c0m4 = ((C59350Tmm) tdl.A04.get()).A04;
            InterfaceC78003jp interfaceC78003jp2 = ((ZeroSDKServiceProvider) c0m4.get()).A00;
            C1O2 c1o2 = interfaceC78003jp2 == null ? C1O2.NORMAL : ((C58412TDu) interfaceC78003jp2.getState()).A04.A01;
            InterfaceC78003jp interfaceC78003jp3 = ((ZeroSDKServiceProvider) c0m4.get()).A00;
            if (interfaceC78003jp3 != null) {
                interfaceC78003jp3.AOu(new SO4(null, c1o2, strA00));
            }
        }
    }
}
