package p000X;

import android.content.Context;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.rsys.camera.gen.CameraModel;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ExecutionException;
import redex.C$StoreFenceHelper;

/* renamed from: X.ABu */
/* loaded from: classes5.dex */
public final class C21190ABu implements C4Bx {

    /* renamed from: $t */
    public final int f763$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C21190ABu(Object obj, Object obj2, int i) {
        this.f763$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.C4Bx
    public void CY1(User user) throws ExecutionException, InterruptedException, NumberFormatException {
        C0X0 childFragmentManager;
        switch (this.f763$t) {
            case 0:
                C24750yX.A0G(user, 0);
                AbstractC272018e.A05(100607);
                Context context = (Context) this.A00;
                C21346AIc c21346AIc = (C21346AIc) this.A01;
                C34447GSv c34447GSv = new C34447GSv(c21346AIc.A01, context);
                String str = user.A17;
                C24750yX.A0C(str);
                c34447GSv.A0I(str, 46, c21346AIc.A02.A0w());
                AbstractC57641SsI.A00(c21346AIc.A00, null, user);
                return;
            case 1:
                C24750yX.A0G(user, 0);
                C1929098e c1929098e = (C1929098e) this.A01;
                GK2 gk2 = (GK2) C273418w.A0D(c1929098e.A03);
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                InterfaceC76673fl interfaceC76673fl = gk2.A00.A00.A00;
                CameraModel cameraModel = (CameraModel) AbstractC186988qx.A04(CameraModel.CONVERTER, ((C40561pr) C1C7.A03(interfaceC76673fl, fbUserSession, 68177)).A01());
                boolean z = cameraModel != null ? cameraModel.cameraOn : false;
                GK2.A00(fbUserSession, gk2, z);
                C03G c03g = new C03G();
                C40601pw c40601pw = (C40601pw) C1C7.A03(interfaceC76673fl, fbUserSession, 68132);
                ADB adb = new ADB(c40601pw, c03g);
                c40601pw.A02(adb);
                C34424GQq c34424GQq = (C34424GQq) AbstractC272018e.A09(interfaceC76673fl, 99573);
                AEP aep = new AEP(gk2, z);
                FNA fna = FNA.A0V;
                EnumC32502FMu enumC32502FMu = EnumC32502FMu.A0B;
                C175308Ge c175308Ge = ((C8QY) C273418w.A0D(gk2.A01)).A02;
                if (c175308Ge == null) {
                    C24750yX.A0O("fragmentManagerProvider");
                    throw C0RU.createAndThrow();
                }
                C8G2 c8g2 = c175308Ge.A00;
                FragmentActivity activity = c8g2.getActivity();
                if (activity == null || activity.isFinishing() || (childFragmentManager = c8g2.getChildFragmentManager()) == null) {
                    throw AnonymousClass001.A0O();
                }
                AEO aeo = new AEO(gk2, adb, c40601pw, z);
                BlockUserFragment blockUserFragment = null;
                String strA00 = AbstractC93724aA.A00(595);
                if (childFragmentManager.A0a(strA00) == null) {
                    if (((C34151G9m) C273418w.A0D(c34424GQq.A02)).A00(null, user)) {
                        C34424GQq.A00(childFragmentManager, fbUserSession, null, fna, enumC32502FMu, c34424GQq, aep, user);
                    } else {
                        BlockUserFragment blockUserFragmentA01 = GGH.A01(fna, enumC32502FMu, user);
                        blockUserFragmentA01.A09 = aeo;
                        blockUserFragmentA01.A08 = null;
                        blockUserFragmentA01.A0x(childFragmentManager, strA00);
                        blockUserFragment = blockUserFragmentA01;
                    }
                }
                c03g.element = blockUserFragment;
                if (blockUserFragment == null) {
                    c40601pw.A03(adb);
                }
                C1929098e.A00(fbUserSession, c1929098e);
                return;
            case 2:
                C24750yX.A0G(user, 0);
                C112695Px c112695Px = (C112695Px) AbstractC93754aD.A0l(82912);
                C35496GtL c35496GtL = (C35496GtL) this.A01;
                SettableFuture settableFutureA04 = c112695Px.A04(c35496GtL.A01, user, false);
                try {
                    C1289265n c1289265n = (C1289265n) C273418w.A0D(c35496GtL.A0E);
                    Object obj = settableFutureA04.get();
                    C24750yX.A0C(obj);
                    c1289265n.A06((ThreadKey) obj, "broadcast_flow");
                    return;
                } catch (InterruptedException | ExecutionException e) {
                    C18960nH.A0J("SendButtonStateEnvironment", "Getting thread key failed", e);
                    ((C1289265n) C273418w.A0D(c35496GtL.A0E)).A06((ThreadKey) this.A00, "broadcast_flow");
                    return;
                }
            default:
                C24750yX.A0G(user, 0);
                C171157yr c171157yr = (C171157yr) this.A01;
                boolean zA1W = C18O.A1W(((C195009Hp) this.A00).A00, C0RG.A01);
                AnonymousClass289 anonymousClass289 = C171157yr.A0B;
                InterfaceC162937jd interfaceC162937jd = c171157yr.A06;
                InterfaceC22035AeX interfaceC22035AeX = c171157yr.A05;
                Context context2 = c171157yr.A00;
                AbstractC93764aE.A0k(2, interfaceC162937jd, interfaceC22035AeX, context2);
                C74D c74d = new C74D();
                c74d.A01 = 12;
                c74d.A02(context2.getString(2132019090));
                c74d.A0Y = true;
                c74d.A08 = interfaceC162937jd;
                c74d.A03(context2.getString(2132019087));
                c74d.A04(C6FS.A1Y.actionName);
                c74d.A0E = 1L;
                String str2 = user.A0a.firstName;
                if (str2 == null) {
                    str2 = "";
                }
                c74d.A05(C18O.A0f(context2, str2, 2132019286));
                c74d.A06(C6FS.A0K.actionName);
                c74d.A0F = 2L;
                c74d.A03 = 2;
                Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                AnonymousClass289 anonymousClass2892 = AIF.A02;
                String str3 = user.A17;
                AIF aif = new AIF();
                aif.A01 = str3;
                aif.A00 = interfaceC22035AeX;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C24750yX.A0G(anonymousClass2892, 0);
                C35821gg c35821ggA00 = C35811gf.A00();
                c35821ggA00.A01(anonymousClass2892, aif);
                c74d.A01(c35821ggA00.A00());
                if (zA1W) {
                    c74d.A0S = "MSGR_COM_MESSAGE_EYE";
                    c74d.A0B = context2.getString(2132019086);
                    c74d.A0P = context2.getString(2132019088);
                    c74d.A0O = "MINUS_CIRCLE";
                    c74d.A0R = context2.getString(2132019089);
                    c74d.A0Q = "INFO_OUTLINE";
                    c74d.A02 = 1;
                    c74d.A00 = 2;
                } else {
                    c74d.A0B = context2.getString(2132019091);
                    c74d.A05 = C01903.pb_j_qps_msgr_ac_caution_message_qp;
                    c74d.A07 = new AII(interfaceC22035AeX, 0);
                    c74d.A02 = 2;
                    c74d.A00 = 0;
                }
                c171157yr.A09(new C143726nf(AbstractC165627oS.A0o(c171157yr.A03), new C142566lf(c74d)));
                return;
        }
    }

    @Override // p000X.C4Bx
    public void onFailure(Throwable th) {
        switch (this.f763$t) {
            case 0:
                break;
            case 1:
                AbstractC165617oR.A0W(th).A09("BlockedParticipantAddedDialogCreator", "Failed to fetch user", th);
                break;
            case 2:
                C24750yX.A0G(th, 0);
                C18960nH.A0J("SendButtonStateEnvironment", AbstractC22351AkC.A00(38), th);
                ((C1289265n) C273418w.A0D(((C35496GtL) this.A01).A0E)).A06((ThreadKey) this.A00, "broadcast_flow");
                break;
            default:
                AnonymousClass794 anonymousClass794 = (AnonymousClass794) this.A01;
                AnonymousClass289 anonymousClass289 = C171157yr.A0B;
                anonymousClass794.A09(null);
                break;
        }
    }
}
