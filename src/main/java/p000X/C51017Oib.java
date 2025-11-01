package p000X;

import android.util.Log;
import androidx.media3.extractor.mkv.MatroskaExtractor;
import java.util.ArrayList;

/* renamed from: X.Oib */
/* loaded from: classes10.dex */
public class C51017Oib implements InterfaceC56065RvF {
    public C132016Je A00;
    public InterfaceC116245dM A01 = InterfaceC116245dM.A00;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    @Override // p000X.InterfaceC56065RvF
    public InterfaceC164687mb[] AKK() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new C6ON(new C6OH(), null, this.A01));
        if (this.A02) {
            arrayListA0t.add(new R0R());
        }
        if (this.A03) {
            arrayListA0t.add(new MatroskaExtractor());
        }
        if (this.A04) {
            try {
                arrayListA0t.add((InterfaceC164687mb) AbstractC50864Ofz.A0u(Class.forName("androidx.media3.extractor.ogg.OggExtractor")));
            } catch (Exception e) {
                Log.e("HeroExtractorsFactory", "Error while creating ogg Extractor", e);
            }
        }
        return (InterfaceC164687mb[]) arrayListA0t.toArray(new InterfaceC164687mb[0]);
    }
}
