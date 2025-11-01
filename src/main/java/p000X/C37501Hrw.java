package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.p116ui.emoji.model.Emoji;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Hrw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37501Hrw extends C4K7 {
    public int A00;
    public int A01;
    public C273418w A02;
    public List A03;
    public Function1 A04;

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        AbstractC37596HtV abstractC37596HtV = (AbstractC37596HtV) c44c;
        C24750yX.A0G(abstractC37596HtV, 0);
        abstractC37596HtV.A0A((Emoji) this.A03.get(i));
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        AbstractC37596HtV abstractC37596HtVByo = ((InterfaceC44270Ktr) C273418w.A0D(this.A02)).Byo(viewGroup);
        View view = abstractC37596HtVByo.A0I;
        AbstractC36440HSv.A0y(view, this.A01, this.A00);
        K0A.A02(view, this, abstractC37596HtVByo, 28);
        return abstractC37596HtVByo;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A03.size();
    }
}
