package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.6ru */
/* loaded from: classes4.dex */
public final class C146096ru {
    public final Context A00;
    public final FbUserSession A01;
    public final CallerContext A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C146106rv A07;
    public final ConcurrentHashMap A08;
    public final AtomicBoolean A09;

    public C146096ru(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        Map map = C08O.A03;
        this.A02 = CallerContext.A0B(AbstractC069208n.A01(C146096ru.class));
        this.A04 = C273318u.A00(82486);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 67754);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 67685);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A06 = C273318u.A01(contextA00, 98415);
        this.A09 = new AtomicBoolean(false);
        this.A08 = new ConcurrentHashMap();
        this.A07 = new C146106rv();
        AvatarConfigRepository avatarConfigRepository = (AvatarConfigRepository) this.A05.A00.get();
        InterfaceC22096Afe interfaceC22096Afe = new InterfaceC22096Afe() { // from class: X.6rw
            @Override // p000X.InterfaceC22096Afe
            public void Bzg() {
                this.A00.A09.set(false);
            }

            @Override // p000X.InterfaceC22096Afe
            public void CcG() {
                this.A00.A09.set(true);
            }
        };
        List list = avatarConfigRepository.A02;
        synchronized (list) {
            list.add(interfaceC22096Afe);
        }
        ((AvatarConfigRepository) this.A05.A00.get()).A02(new InterfaceC162157iH() { // from class: X.6rx
            @Override // p000X.InterfaceC162157iH
            public void CYE(boolean z) {
                this.A00.A09.set(z);
            }
        });
    }

    public final C141146iw A00(InterfaceC22129AgF interfaceC22129AgF, String str) {
        C141146iw c141146iw;
        String str2;
        String str3 = str == null ? "\u1f44d" : str;
        BWS bws = (BWS) this.A08.get(str3);
        if (bws == null) {
            return null;
        }
        C03G c03g = new C03G();
        C21306AGm c21306AGm = new C21306AGm(bws, interfaceC22129AgF, str3, c03g);
        BWS bwsA01 = A01(str);
        if (bwsA01 == null || (str2 = bwsA01.f1127id) == null) {
            c141146iw = null;
        } else {
            c141146iw = new C141146iw(this.A00, c21306AGm);
            c141146iw.A05(this.A01, new C82W(this.A02, this.A07, str2, 255, 0, true, false, true, false, false));
        }
        c03g.element = c141146iw;
        return c141146iw;
    }

    @NeverInline
    public final BWS A01(String str) {
        if (!((C113975Wi) C273418w.A0D(this.A03)).A01()) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.A08;
        if (str == null) {
            str = "\u1f44d";
        }
        return (BWS) concurrentHashMap.get(str);
    }

    public void A02(OV2 ov2, String str) {
        C0M4 c0m4 = this.A06.A00;
        ((C125375vG) c0m4.get()).A00 = new C49205Njj(this, ov2, 0);
        C125375vG c125375vG = (C125375vG) c0m4.get();
        BWS bwsA01 = A01(str);
        c125375vG.A00(new C156977Xi(AbstractC16250gj.A1F(bwsA01 != null ? bwsA01.f1127id : null)));
    }

    @NeverInline
    public void A03(InterfaceC22129AgF interfaceC22129AgF, String str) {
        if (((C113975Wi) C273418w.A0D(this.A03)).A01()) {
            if (str == null) {
                str = "\u1f44d";
            }
            ((D4G) C273418w.A0D(this.A04)).A01(this.A01, new C21366AIw(this, interfaceC22129AgF, str), str);
        }
    }
}
