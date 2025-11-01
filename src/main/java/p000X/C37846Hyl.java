package p000X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hyl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37846Hyl extends C4JS {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ InterfaceC44449Kwr A02;
    public final /* synthetic */ C876846i A03;

    public C37846Hyl(FbUserSession fbUserSession, InterfaceC44449Kwr interfaceC44449Kwr, C876846i c876846i, int i) {
        this.A03 = c876846i;
        this.A02 = interfaceC44449Kwr;
        this.A01 = fbUserSession;
        this.A00 = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0104 A[Catch: all -> 0x0129, TryCatch #0 {all -> 0x0129, blocks: (B:7:0x0010, B:9:0x0016, B:11:0x001d, B:12:0x0035, B:14:0x0057, B:16:0x005b, B:32:0x010a, B:29:0x00fc, B:31:0x0104, B:17:0x0073, B:19:0x0099, B:21:0x009d, B:23:0x00bd, B:24:0x00dc, B:25:0x00e4, B:26:0x00f1, B:33:0x0110), top: B:46:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0110 A[Catch: all -> 0x0129, TRY_LEAVE, TryCatch #0 {all -> 0x0129, blocks: (B:7:0x0010, B:9:0x0016, B:11:0x001d, B:12:0x0035, B:14:0x0057, B:16:0x005b, B:32:0x010a, B:29:0x00fc, B:31:0x0104, B:17:0x0073, B:19:0x0099, B:21:0x009d, B:23:0x00bd, B:24:0x00dc, B:25:0x00e4, B:26:0x00f1, B:33:0x0110), top: B:46:0x0010 }] */
    @Override // p000X.C4JS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(C4AG c4ag) {
        KDR kdrA00;
        KDR kdrA002;
        C2D2 c2d2AM2;
        if (c4ag == null || c4ag.BAr() == null) {
            this.A02.Bru();
            return;
        }
        List list = (List) c4ag.BAr();
        if (list != null) {
            try {
                if (list.isEmpty()) {
                    this.A02.Bru();
                } else if (list.size() == 1) {
                    C18960nH.A0F(AbstractC76793hO.A00(314), "Only one image was fetched for group thread tile.");
                    this.A02.Bw2((C2D2) C18N.A0p(list));
                } else {
                    C876846i c876846i = this.A03;
                    FbUserSession fbUserSession = this.A01;
                    int i = this.A00;
                    CallerContext callerContext = C876846i.A0M;
                    C40822JTy c40822JTy = (C40822JTy) c876846i.A0B.get();
                    C24750yX.A0G(fbUserSession, 0);
                    if (((C48202Ak) C273418w.A0D(c40822JTy.A02)).A01()) {
                        kdrA00 = c40822JTy.A00;
                        if (kdrA00 == null) {
                            Paint paintA0U = AbstractC36435HSq.A0U();
                            paintA0U.setColor(-1);
                            C273418w.A0G(c40822JTy.A06);
                            kdrA00 = C41099Jc8.A00(paintA0U, 4.0f, 2);
                            c40822JTy.A00 = kdrA00;
                        }
                        c2d2AM2 = kdrA00.AM2(c876846i.A04, list, i);
                        if (c2d2AM2 == null) {
                            this.A02.Bw2(c2d2AM2);
                        } else {
                            this.A02.Bru();
                        }
                    } else {
                        C0M4 c0m4 = c40822JTy.A04.A00;
                        C0M4 c0m42 = ((C63L) c0m4.get()).A00.A00;
                        c0m42.get();
                        c0m42.get();
                        C1BN.A0A();
                        if (C18N.A1X(C1CO.A08(), 36310516813726121L)) {
                            kdrA00 = c40822JTy.A01;
                            if (kdrA00 == null) {
                                Paint paintA0U2 = AbstractC36435HSq.A0U();
                                AbstractC36437HSs.A1E(paintA0U2, PorterDuff.Mode.CLEAR);
                                if (C18N.A1X(C273418w.A09(((C63L) c0m4.get()).A00), 36310516813791658L)) {
                                    C273418w.A0G(c40822JTy.A05);
                                    KDQ kdq = new KDQ();
                                    kdq.A03 = paintA0U2;
                                    kdq.A00 = 3.0f;
                                    Context contextA0D = C18N.A0D();
                                    kdq.A02 = contextA0D;
                                    kdq.A01 = C0CS.A00(contextA0D, 3.0f);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    kdrA002 = kdq;
                                } else {
                                    C273418w.A0G(c40822JTy.A06);
                                    kdrA002 = C41099Jc8.A00(paintA0U2, 3.0f, 3);
                                }
                                C24750yX.A0F(kdrA002);
                                kdrA00 = kdrA002;
                                c40822JTy.A01 = kdrA00;
                            }
                        } else {
                            kdrA00 = (KDP) C273418w.A0D(c40822JTy.A03);
                        }
                    }
                    if (kdrA00 != null) {
                        c2d2AM2 = kdrA00.AM2(c876846i.A04, list, i);
                        if (c2d2AM2 == null) {
                        }
                    }
                    this.A02.Bru();
                }
            } finally {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((C2D2) it.next()).close();
                }
            }
        }
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        this.A02.Bru();
    }
}
