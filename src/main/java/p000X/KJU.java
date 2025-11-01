package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class KJU implements C4LW {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C41996JtR A02;
    public final /* synthetic */ File A03;
    public final /* synthetic */ Function1 A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    public KJU(Context context, FbUserSession fbUserSession, C41996JtR c41996JtR, File file, Function1 function1, boolean z, boolean z2, boolean z3) {
        this.A05 = z;
        this.A03 = file;
        this.A07 = z2;
        this.A02 = c41996JtR;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A06 = z3;
        this.A04 = function1;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        C18960nH.A0Q("SaveToGalleryDownloader", th, "Unable to save file");
        this.A04.invoke(AbstractC93754aD.A0y("reason for failure", AbstractC10760Rg.A1C("Unable to save file: ", th), C18N.A17("save result", "false")));
        if (this.A07) {
            return;
        }
        ((EEN) C273418w.A0D(this.A02.A03)).A00(this.A00, this.A06 ? 2132023707 : 2132035238);
    }

    @Override // p000X.C4LW
    public void onSuccess(Object obj) {
        if (this.A05) {
            boolean z = C54098Qox.A0u;
            QYC.A00.A00(new C54098Qox(this.A03.getAbsolutePath()));
        }
        if (!this.A07) {
            ((EEN) C273418w.A0D(this.A02.A03)).A00(this.A00, this.A06 ? 2132023708 : 2132035239);
        }
        this.A04.invoke(AbstractC93754aD.A0y("saved media uri", Uri.fromFile(this.A03).toString(), C18N.A17("save result", "true")));
    }
}
