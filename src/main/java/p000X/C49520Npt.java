package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Npt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49520Npt implements InterfaceC75683dS, C48S {
    public long A02;
    public ArrayList A03;
    public final MediaResource A05;
    public final String A06;
    public final /* synthetic */ C46906MVt A07;
    public boolean A04 = false;
    public long A00 = 0;
    public long A01 = 0;

    public C49520Npt(C46906MVt c46906MVt, MediaResource mediaResource, String str, long j) {
        this.A07 = c46906MVt;
        this.A02 = j;
        this.A05 = mediaResource;
        this.A06 = str;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.A03 = arrayListA0t;
        NNH nnh = c46906MVt.A04;
        FbUserSession fbUserSession = c46906MVt.A01;
        C24750yX.A0G(fbUserSession, 0);
        arrayListA0t.add(new C49518Npr(fbUserSession, nnh));
        ArrayList arrayList = this.A03;
        C48370N0n c48370N0n = c46906MVt.A08;
        c48370N0n.getClass();
        arrayList.add(new C49517Npq(c48370N0n));
    }

    private void A00(long j) {
        this.A01 = Math.max(j + this.A00, this.A01);
        Iterator it = this.A03.iterator();
        while (it.hasNext()) {
            ((InterfaceC75683dS) it.next()).CMt(this.A01, this.A02);
        }
        C46906MVt c46906MVt = this.A07;
        AbstractC44813L6s.A0r(this.A05, c46906MVt.A02, AbstractC93724aA.A00(34), (this.A01 * 1.0d) / this.A02);
        C49021NfA c49021NfA = c46906MVt.A07;
        String str = this.A06;
        long j2 = this.A01;
        synchronized (c49021NfA) {
            InterfaceC50553OYf interfaceC50553OYf = c49021NfA.A03;
            Long l = (Long) interfaceC50553OYf.AsH(str);
            if ((l == null || l.longValue() == 0) && j2 > 0) {
                interfaceC50553OYf.Cju(str, Long.valueOf(j2));
                if (C49021NfA.A00(c49021NfA)) {
                    try {
                        c49021NfA.A00.write(str, C2L7.A02(j2));
                    } catch (Exception e) {
                        C18N.A0I(c49021NfA.A02).softReport("ResumableUploadCache_disk_cache_store_failed cd_v2", e);
                    }
                }
            }
        }
    }

    @Override // p000X.C48S
    public void Bli() {
        this.A04 = true;
    }

    @Override // p000X.InterfaceC75683dS
    public void CMt(long j, long j2) {
        if (this.A04) {
            return;
        }
        A00(j);
    }

    @Override // p000X.C48S
    public void CcY(long j) {
        if (this.A04) {
            A00(j);
        }
    }
}
