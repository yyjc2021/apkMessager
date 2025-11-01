package p000X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.richdocument.fonts.FontResourceCache$FontResourceEntry;
import com.google.common.p123io.Files;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O0Z implements InterfaceC162827jS {
    public final FbUserSession A00;
    public final C48397N2p A01;
    public final String A02;
    public final String A03;
    public final /* synthetic */ C49193Nj6 A04;

    public O0Z(FbUserSession fbUserSession, C49193Nj6 c49193Nj6, String str, String str2) {
        AbstractC93764aE.A0k(2, fbUserSession, str, str2);
        this.A04 = c49193Nj6;
        this.A00 = fbUserSession;
        this.A02 = str;
        this.A03 = str2;
        this.A01 = new C48397N2p(str, str2);
    }

    private final boolean A00(InputStream inputStream, String str) {
        String str2 = this.A02;
        String str3 = this.A03;
        C18Q.A0W(str2, str3, str);
        C46443M1r c46443M1r = new C46443M1r();
        c46443M1r.A01 = str2;
        c46443M1r.A02 = str3;
        c46443M1r.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C49193Nj6 c49193Nj6 = this.A04;
        String str4 = C49193Nj6.__redex_internal_original_name;
        InterfaceC76133eY interfaceC76133eYA00 = ((L8R) C273418w.A0D(c49193Nj6.A03)).A00(c46443M1r, inputStream);
        C24750yX.A0K(interfaceC76133eYA00, AbstractC93724aA.A00(1445));
        try {
            Typeface.createFromFile(((C114045Wp) interfaceC76133eYA00).A00);
            return true;
        } catch (Exception e) {
            AbstractC19000nL.A04("FetchFontExecutor", AbstractC93724aA.A00(695), e);
            C273418w.A06(c49193Nj6.A02).DBI("FetchFontExecutor", AnonymousClass001.A0Z(c46443M1r, AbstractC93724aA.A00(738), AnonymousClass001.A0k()));
            return false;
        }
    }

    @Override // p000X.InterfaceC162827jS
    public /* bridge */ /* synthetic */ Object BQp(InputStream inputStream, Integer num, long j) throws IOException {
        ArrayList arrayListA19 = AbstractC44812L6r.A19(inputStream);
        InputStream bufferedInputStream = new BufferedInputStream(inputStream);
        bufferedInputStream.mark(32);
        ZipInputStream zipInputStream = new ZipInputStream(bufferedInputStream);
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        if (nextEntry == null) {
            bufferedInputStream.reset();
            String str = this.A02;
            if (A00(bufferedInputStream, str)) {
                arrayListA19.add(str);
            }
            bufferedInputStream.close();
        } else {
            while (true) {
                if (!nextEntry.isDirectory()) {
                    String strA02 = Files.A02(nextEntry.getName());
                    C24750yX.A0F(strA02);
                    if (A00(zipInputStream, strA02)) {
                        arrayListA19.add(strA02);
                    }
                    zipInputStream.closeEntry();
                    nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        break;
                    }
                }
            }
        }
        zipInputStream.close();
        C49193Nj6.A05.remove(this.A01);
        return new FontResourceCache$FontResourceEntry(this.A02, this.A03, arrayListA19);
    }
}
