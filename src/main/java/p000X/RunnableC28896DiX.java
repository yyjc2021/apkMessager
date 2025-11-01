package p000X;

import android.graphics.Bitmap;
import com.facebook.ipc.media.data.MimeType;
import com.google.common.util.concurrent.SettableFuture;
import java.io.File;
import java.io.IOException;

/* renamed from: X.DiX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28896DiX implements Runnable {
    public static final String __redex_internal_original_name = "ImageUploader$uploadBitmapImage$1";
    public final /* synthetic */ C2D2 A00;
    public final /* synthetic */ L9S A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ D3J A03;
    public final /* synthetic */ SettableFuture A04;
    public final /* synthetic */ File A05;

    public RunnableC28896DiX(C2D2 c2d2, L9S l9s, C273418w c273418w, D3J d3j, SettableFuture settableFuture, File file) {
        this.A00 = c2d2;
        this.A05 = file;
        this.A03 = d3j;
        this.A04 = settableFuture;
        this.A01 = l9s;
        this.A02 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                Bitmap bitmapA0C = AbstractC22357AkI.A0C(this.A00);
                InterfaceC55796Rpq interfaceC55796Rpq = (InterfaceC55796Rpq) C273418w.A0D(this.A02);
                File file = this.A05;
                interfaceC55796Rpq.AHD(bitmapA0C, file, 90);
                D3J d3j = this.A03;
                SettableFuture settableFuture = this.A04;
                C24750yX.A0F(settableFuture);
                String string = MimeType.A05.toString();
                C29682Dwb c29682DwbA01 = C29682Dwb.A01(this.A01, 19);
                C104054tn c104054tn = d3j.A02.A00;
                C44926LCt c44926LCt = new C44926LCt(file, string);
                C51313OqE c51313OqE = new C51313OqE(EnumC44931LCz.A0e);
                c51313OqE.A04(Px6.A00());
                d3j.A00 = c104054tn.DBu(new C51316OqH(c51313OqE), c44926LCt, new DIU(0, d3j, settableFuture, c29682DwbA01));
            } catch (IOException e) {
                this.A04.setException(e);
                this.A01.A0B("MSGR_TEMP_GENAI_IMAGE_");
            }
        } finally {
            C2D2.A04(this.A00);
        }
    }
}
