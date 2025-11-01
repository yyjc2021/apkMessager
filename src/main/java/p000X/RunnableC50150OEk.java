package p000X;

import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.util.concurrent.SettableFuture;
import java.io.File;
import java.io.FileOutputStream;

/* renamed from: X.OEk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50150OEk implements Runnable {
    public static final String __redex_internal_original_name = "CustomThemeImageUploader$uploadThemeImage$1";
    public final /* synthetic */ InterfaceC55860RrE A00;
    public final /* synthetic */ C27236CrA A01;
    public final /* synthetic */ MediaResource A02;
    public final /* synthetic */ SettableFuture A03;

    public RunnableC50150OEk(InterfaceC55860RrE interfaceC55860RrE, C27236CrA c27236CrA, MediaResource mediaResource, SettableFuture settableFuture) {
        this.A01 = c27236CrA;
        this.A02 = mediaResource;
        this.A00 = interfaceC55860RrE;
        this.A03 = settableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File file;
        C03G c03gA0x = AbstractC22352AkD.A0x();
        try {
            C27236CrA c27236CrA = this.A01;
            MediaResource mediaResource = this.A02;
            C46045LoY c46045LoYA01 = ((NF1) C273418w.A0D(c27236CrA.A01)).A01(mediaResource);
            File fileCreateTempFile = File.createTempFile("CustomThemeImageUploader_tmp", ".tmp");
            FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileCreateTempFile);
            c46045LoYA01.A04(fileOutputStreamA0b);
            fileOutputStreamA0b.close();
            String str = mediaResource.A0y;
            if (str == null) {
                str = "image/jpeg";
            }
            C24750yX.A0F(fileCreateTempFile);
            C44926LCt c44926LCt = new C44926LCt(fileCreateTempFile, str);
            c03gA0x.element = c44926LCt;
            InterfaceC55860RrE interfaceC55860RrE = this.A00;
            C51313OqE c51313OqE = new C51313OqE(EnumC44931LCz.A0f);
            c51313OqE.A04(Px6.A00());
            interfaceC55860RrE.DBu(new C51316OqH(c51313OqE), c44926LCt, new C49343NmT(c03gA0x, this.A03, 1));
        } catch (Throwable th) {
            C44926LCt c44926LCt2 = (C44926LCt) c03gA0x.element;
            if (c44926LCt2 != null && (file = c44926LCt2.A01) != null) {
                file.delete();
            }
            this.A03.setException(th);
        }
    }
}
