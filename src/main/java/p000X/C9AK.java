package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9AK, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9AK extends C4K7 {
    public ImmutableList A00 = C18N.A0c();

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        C24750yX.A0G(c44c, 0);
        String str = (String) AbstractC93744aC.A0g(this.A00, i);
        C24750yX.A0G(str, 0);
        View view = c44c.A0I;
        C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.messaging.rtc.incall.impl.dominantspeaker.DominantSpeakerModeParticipantContainer");
        C176298Ky c176298Ky = (C176298Ky) ((C197969Vs) view).A06.getValue();
        if (str.equals(c176298Ky.A06)) {
            return;
        }
        c176298Ky.A06 = str;
        C176298Ky.A00(c176298Ky);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        List list = C44C.A0J;
        C197969Vs c197969Vs = new C197969Vs(AbstractC93734aB.A0B(viewGroup));
        c197969Vs.A04 = AbstractC165607oQ.A0M();
        Context contextA0B = AbstractC93734aB.A0B(c197969Vs);
        c197969Vs.A05 = C27791Ba.A00(contextA0B, 66911);
        c197969Vs.A06 = C187138rF.A01(c197969Vs, 10);
        LayoutInflater.from(contextA0B).inflate(C01932._name_removed__res_0x7f1e013f, c197969Vs);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(contextA0B.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190027), contextA0B.getResources().getDimensionPixelSize(2132344937));
        marginLayoutParams.setMarginEnd(contextA0B.getResources().getDimensionPixelSize(2132344911));
        c197969Vs.setLayoutParams(marginLayoutParams);
        ViewGroup viewGroup2 = (ViewGroup) c197969Vs.requireViewById(R.id._name_removed__res_0x7f0b10af);
        C24750yX.A0G(viewGroup2, 0);
        c197969Vs.A02 = viewGroup2;
        c197969Vs.A01 = c197969Vs.requireViewById(R.id._name_removed__res_0x7f0b1426);
        c197969Vs.A00 = c197969Vs.requireViewById(R.id._name_removed__res_0x7f0b0ced);
        GlyphView glyphView = (GlyphView) c197969Vs.requireViewById(R.id._name_removed__res_0x7f0b13a7);
        c197969Vs.A03 = glyphView;
        if (glyphView == null) {
            C24750yX.A0O("screenSharingIcon");
            throw C0RU.createAndThrow();
        }
        glyphView.setImageDrawable(AbstractC165617oR.A0D(c197969Vs.A04).A09(EnumC34131dQ.A6a));
        c197969Vs.setOnClickListener(A8B.A00(c197969Vs, 37));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C9AS(c197969Vs);
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A00.size();
    }
}
