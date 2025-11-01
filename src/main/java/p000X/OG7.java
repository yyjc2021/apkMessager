package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.util.List;

/* loaded from: classes9.dex */
public final class OG7 implements Runnable {
    public static final String __redex_internal_original_name = "CloakingProactiveGraphQL$uploadProactiveSignals$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ EZI A02;
    public final /* synthetic */ ListenableFuture A03;
    public final /* synthetic */ File A04;
    public final /* synthetic */ File A05;
    public final /* synthetic */ Integer A06;
    public final /* synthetic */ Integer A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ List A0B;
    public final /* synthetic */ List A0C;
    public final /* synthetic */ C03G A0D;

    public OG7(Context context, FbUserSession fbUserSession, EZI ezi, ListenableFuture listenableFuture, File file, File file2, Integer num, Integer num2, String str, String str2, String str3, List list, List list2, C03G c03g) {
        this.A03 = listenableFuture;
        this.A0D = c03g;
        this.A02 = ezi;
        this.A08 = str;
        this.A09 = str2;
        this.A0B = list;
        this.A0C = list2;
        this.A0A = str3;
        this.A07 = num;
        this.A06 = num2;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A05 = file;
        this.A04 = file2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File file;
        C53928Qj7 c53928Qj7;
        try {
            C53928Qj7 c53928Qj72 = (C53928Qj7) this.A03.get();
            if (c53928Qj72 != null) {
                this.A02.A0A("screenshot_handle", c53928Qj72.A05);
            }
            Object obj = this.A0D.element;
            if (obj != null && (c53928Qj7 = (C53928Qj7) ((ListenableFuture) obj).get()) != null) {
                this.A02.A0A("html_handle", c53928Qj7.A05);
            }
            EZI ezi = this.A02;
            ezi.A0A("page_body_text", this.A08);
            ezi.A0A("page_title", this.A09);
            ezi.A0B("image_urls", this.A0B);
            ezi.A0B("url_chain", this.A0C);
            ezi.A0A("tracking_codes", this.A0A);
            ezi.A09("screenshot_trigger_type", this.A07);
            ezi.A09("organic_chain_length", this.A06);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A01(ezi, "input");
            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C45525LfN.class, "CloakingProactiveMutation", null, "input", "fbandroid", 2092208065, 128, 1210239481L, 1210239481L, false, true));
            C1OB c1obA02 = C1O9.A02(this.A01);
            AbstractC93734aB.A1N(c99824lLA02, 594498908073898L);
            c1obA02.A04(c99824lLA02).get();
            this.A05.delete();
            file = this.A04;
            if (file == null) {
                return;
            }
        } catch (Exception unused) {
            this.A05.delete();
            file = this.A04;
            if (file == null) {
                return;
            }
        } catch (Throwable th) {
            this.A05.delete();
            File file2 = this.A04;
            if (file2 != null) {
                AbstractC44812L6r.A1T(file2);
            }
            throw th;
        }
        if (file.exists()) {
            file.delete();
        }
    }
}
