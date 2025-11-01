package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.google.common.base.Objects;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R4S implements C4G0, InterfaceC50454OTk {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;

    @Override // p000X.InterfaceC50454OTk
    public boolean AEC(FbUserSession fbUserSession, String str) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0195  */
    @Override // p000X.C4G0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult BQf(C1NL c1nl) throws Throwable {
        AbstractC46705MMl p1o;
        String str = c1nl.A06;
        if (!Objects.equal(C18M.A00(254), str)) {
            throw AbstractC10760Rg.A04(AbstractC93724aA.A00(25), str);
        }
        Bundle bundle = c1nl.A00;
        MediaResource mediaResource = (MediaResource) bundle.getParcelable("mediaResource");
        boolean z = bundle.getBoolean(AbstractC22351AkC.A00(738), false);
        try {
            if (mediaResource == null) {
                return new OperationResult(AnonymousClass001.A0P("mediaResource is null"));
            }
            HTL htl = (HTL) AbstractC272018e.A05(444);
            FbUserSession fbUserSession = this.A01;
            AbstractC272018e.A0F(htl);
            try {
                C24750yX.A0G(fbUserSession, 1);
                C53497QKg c53497QKg = new C53497QKg();
                c53497QKg.A01 = fbUserSession;
                c53497QKg.A05 = C273318u.A00(148397);
                c53497QKg.A00 = C18N.A0D();
                c53497QKg.A02 = C273518x.A00(16397);
                c53497QKg.A04 = C273318u.A00(148398);
                c53497QKg.A03 = C273318u.A00(132665);
                Integer num = C0RG.A00;
                c53497QKg.A06 = AnonymousClass016.A00(num, new C29680DwZ(c53497QKg, 12));
                c53497QKg.A07 = AnonymousClass016.A00(num, new C29680DwZ(c53497QKg, 13));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                if (z) {
                    C53734QZx c53734QZxA00 = ((C53704QYf) C273418w.A0D(c53497QKg.A05)).A00(c53497QKg.A01, mediaResource, ((C48259MyB) C273418w.A0D(c53497QKg.A03)).A00());
                    Object value = c53497QKg.A06.getValue();
                    C24750yX.A0C(value);
                    C40915JXs c40915JXs = (C40915JXs) value;
                    C53383QEu c53383QEu = (C53383QEu) AbstractC272018e.A05(100971);
                    String path = mediaResource.A0G.getPath();
                    if (path == null) {
                        path = "";
                    }
                    C54044Qmv c54044QmvA01 = c40915JXs.A01(c53383QEu, mediaResource, path, AnonymousClass001.A1S(mediaResource.A0L));
                    M20 m20 = new M20(c53497QKg.A01, mediaResource);
                    C53692QXa c53692QXaA00 = C53497QKg.A00(c53497QKg, c53734QZxA00, m20, c54044QmvA01, true);
                    C53903QiJ c53903QiJA0A = null;
                    try {
                        try {
                            RBA rba = new RBA();
                            Object value2 = c53497QKg.A06.getValue();
                            C24750yX.A0C(value2);
                            c53903QiJA0A = AbstractC54083QoE.A0A(c53497QKg.A00, null, null, null, null, rba, null, new RBP(AbstractC53315QBw.A00, true), ((C40915JXs) value2).A02(), new QZ6(c53692QXaA00), null, null, 0, 131040);
                            int i = mediaResource.A02;
                            if (i < 0) {
                                i = 0;
                            }
                            C53903QiJ.A02(c53903QiJA0A, AbstractC16250gj.A1E(Long.valueOf(i)));
                            c53903QiJA0A.A03();
                            p1o = m20.A00;
                        } catch (Exception e) {
                            p1o = new P1o("error_while_retrieving_frame", e);
                            if (c53903QiJA0A != null) {
                                c53903QiJA0A.A03();
                            }
                        }
                    } catch (Throwable th) {
                        if (c53903QiJA0A == null) {
                            throw th;
                        }
                        c53903QiJA0A.A03();
                        throw th;
                    }
                } else {
                    C53734QZx c53734QZxA002 = ((C53704QYf) C273418w.A0D(c53497QKg.A05)).A00(c53497QKg.A01, mediaResource, ((C48259MyB) C273418w.A0D(c53497QKg.A03)).A00());
                    Object value3 = c53497QKg.A06.getValue();
                    C24750yX.A0C(value3);
                    C40915JXs c40915JXs2 = (C40915JXs) value3;
                    C53383QEu c53383QEu2 = (C53383QEu) AbstractC272018e.A05(100971);
                    String path2 = mediaResource.A0G.getPath();
                    if (path2 == null) {
                        path2 = "";
                    }
                    MusicData musicData = mediaResource.A0L;
                    C54044Qmv c54044QmvA012 = c40915JXs2.A01(c53383QEu2, mediaResource, path2, AnonymousClass001.A1S(musicData));
                    if (mediaResource.A18) {
                        boolean z2 = musicData == null;
                        M20 m202 = new M20(c53497QKg.A01, mediaResource);
                        C53692QXa c53692QXaA002 = C53497QKg.A00(c53497QKg, c53734QZxA002, m202, c54044QmvA012, z2);
                        try {
                            C53569QOl c53569QOl = new C53569QOl();
                            c53569QOl.A0C = new QZ6(c53692QXaA002);
                            c53569QOl.A00 = c53497QKg.A00;
                            c53569QOl.A07 = (C49830O0i) C273418w.A0D(c53497QKg.A04);
                            c53569QOl.A0E = (AnonymousClass469) C273418w.A0D(c53497QKg.A02);
                            c53569QOl.A0A = new RBO();
                            c53569QOl.A08 = new RBA();
                            c53569QOl.A09 = new RBC();
                            AbstractC54083QoE.A02(c53569QOl.A00()).DLM();
                            p1o = m202.A00;
                        } catch (Exception e2) {
                            p1o = new P1o("error_in_transcoding", e2);
                        }
                    }
                }
                if (!(p1o instanceof C46244Luc)) {
                    if (!(p1o instanceof P1o)) {
                        return new OperationResult(AnonymousClass001.A0P("still in loading state"));
                    }
                    P1o p1o2 = (P1o) p1o;
                    return new OperationResult(AbstractC50863Ofy.A0h(p1o2.A00, p1o2.A01));
                }
                MediaResource mediaResource2 = ((C46244Luc) p1o).A00;
                C49Y c49y = (C49Y) this.A02.get();
                Intent intent = new Intent(AbstractC93724aA.A00(136));
                intent.putExtra("resource", mediaResource2);
                c49y.Cur(intent);
                return OperationResult.A05(mediaResource2);
            } catch (Throwable th2) {
                AbstractC272018e.A0D();
                throw th2;
            }
        } catch (Exception e3) {
            return new OperationResult(e3);
        }
    }
}
