package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;

/* renamed from: X.LCr */
/* loaded from: classes9.dex */
public final class CallableC44924LCr implements Callable {

    /* renamed from: $t */
    public final int f2690$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public CallableC44924LCr(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2690$t = i;
        this.A02 = obj3;
        this.A01 = obj;
        this.A00 = obj4;
        this.A03 = obj2;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws IOException {
        if (2 - this.f2690$t != 0) {
            return ((C104044tm) this.A00).A00.A05(null, (InterfaceC93664a3) this.A01, (C863740i) this.A03, this.A02);
        }
        FbUserSession fbUserSession = (FbUserSession) this.A02;
        Context context = (Context) this.A01;
        Uri uri = (Uri) this.A03;
        String strA00 = AbstractC155987Tk.A00(context, uri);
        C0MD c0md = new C0MD();
        C0MD.A05(context, uri, c0md, C0XS.A03, strA00);
        C09370Kj c09370KjA0A = c0md.A0A();
        File fileA0F = AnonymousClass001.A0F(c09370KjA0A.getParentFile(), strA00);
        AbstractC44812L6r.A1T(fileA0F);
        if (!c09370KjA0A.renameTo(fileA0F)) {
            throw AnonymousClass001.A0H("Error renaming file in FilePickerSelectionHandler.kt");
        }
        Uri uriFromFile = Uri.fromFile(fileA0F);
        Parcelable.Creator creator = MediaResource.CREATOR;
        C5VS c5vs = new C5VS();
        C24750yX.A0F(uriFromFile);
        c5vs.A03(uriFromFile);
        c5vs.A07(C5VO.A0A);
        c5vs.A0r = strA00;
        C0M4 c0m4 = AbstractC205109oC.A01.A00;
        c5vs.A0x = ((C5VN) c0m4.get()).A0B(uriFromFile);
        ((C5VN) c0m4.get()).A0C(fbUserSession, c5vs);
        return new MediaResource(c5vs);
    }
}
