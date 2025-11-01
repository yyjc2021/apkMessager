package p000X;

import com.facebook.fury.context.ReqContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public final class LA0 implements Callable {

    /* renamed from: $t */
    public final int f2674$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public LA0(int i, Object obj, Object obj2, Object obj3) {
        this.f2674$t = i;
        this.A02 = obj2;
        this.A00 = obj;
        this.A01 = obj3;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws IOException {
        Object obj;
        Boolean boolValueOf;
        ReqContext reqContextA00;
        try {
            switch (this.f2674$t) {
                case 0:
                    obj = this.A01;
                    reqContextA00 = AbstractC29731Ko.A00(obj);
                    boolValueOf = Boolean.valueOf(C52292Tj.A02((InterfaceC90034Hy) this.A00, (C52292Tj) this.A02));
                    break;
                case 1:
                    obj = this.A01;
                    boolValueOf = null;
                    reqContextA00 = AbstractC29731Ko.A00(obj);
                    C52292Tj c52292Tj = (C52292Tj) this.A02;
                    C52302Tk c52302Tk = c52292Tj.A03;
                    InterfaceC90034Hy interfaceC90034Hy = (InterfaceC90034Hy) this.A00;
                    c52302Tk.A02(interfaceC90034Hy);
                    c52292Tj.A00.Cnz(interfaceC90034Hy);
                    break;
                default:
                    C32740Fac c32740Fac = (C32740Fac) this.A02;
                    C104054tn c104054tn = c32740Fac.A01.A00;
                    C24750yX.A0G(c104054tn, 1);
                    C46045LoY c46045LoYA01 = c32740Fac.A04.A01((MediaResource) this.A01);
                    String str = ((AbstractC90994Mq) c46045LoYA01).A00;
                    C24750yX.A0C(str);
                    File fileCreateTempFile = File.createTempFile("upload", ".jpg");
                    FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileCreateTempFile);
                    c46045LoYA01.A04(fileOutputStreamA0b);
                    fileOutputStreamA0b.close();
                    C24750yX.A0F(fileCreateTempFile);
                    return c104054tn.DLF(c104054tn.DBu(AbstractC44812L6r.A0Q(), new C44926LCt(fileCreateTempFile, str), null));
            }
            return boolValueOf;
        } finally {
        }
    }
}
