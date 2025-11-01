package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.montage.composer.p054ui.EditorToolsIcon;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.google.common.collect.ImmutableSet;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JXU {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public C0M4 A0I;
    public C0M4 A0J;
    public C0M4 A0K;
    public C0M4 A0L;
    public C0M4 A0M;
    public C0M4 A0N;
    public C0M4 A0O;
    public C0M4 A0P;
    public C0M4 A0Q;
    public C0M4 A0R;
    public C0M4 A0S;
    public C0M4 A0T;
    public C0M4 A0U;
    public C0M4 A0V;
    public C0M4 A0W;
    public C0M4 A0X;
    public C0M4 A0Y;
    public C0M4 A0Z;
    public C42041JuR A0a;
    public MediaPickerEnvironment A0b;
    public J8Q A0c;
    public C41624Jkf A0d;
    public C41977Jt8 A0e;
    public KDA A0f;
    public InterfaceC165107nL A0g;
    public ImmutableSet A0h;

    public static JEJ A00(JXU jxu) {
        return (JEJ) jxu.A04.get();
    }

    public IZP A01(C40642JMk c40642JMk, C6HZ c6hz, JY3 jy3) {
        C4MP c4mpA0W = AbstractC36436HSr.A0W(this.A0H);
        FbUserSession fbUserSession = this.A01;
        ViewGroup viewGroup = this.A0e.A00;
        J8Q j8q = this.A0c;
        ImmutableSet immutableSet = this.A0h;
        KDA kda = this.A0f;
        AbstractC272018e.A0F(c4mpA0W);
        try {
            final IZP izp = new IZP(viewGroup, j8q, c6hz, null, true);
            izp.A01 = C271918d.A00(550);
            izp.A02 = AbstractC36436HSr.A0a();
            izp.A03 = AbstractC36437HSs.A0h();
            izp.A00 = fbUserSession;
            izp.A06 = c40642JMk;
            izp.A09 = immutableSet;
            izp.A08 = jy3;
            jy3.A04.add(new IZW(izp));
            izp.A05 = j8q;
            izp.A07 = kda;
            kda.A0Q.A0W.add(new InterfaceC44291KuC() { // from class: X.KD7
                @Override // p000X.InterfaceC44291KuC
                public final void CGP(MusicData musicData) {
                    IZP izp2 = izp;
                    String str = musicData == null ? null : musicData.A09;
                    C42026Ju5 c42026Ju5 = izp2.A04;
                    if (c42026Ju5 != null) {
                        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5G;
                        if (str == null) {
                            EditorToolsIcon editorToolsIcon = c42026Ju5.A0Z;
                            AbstractC36436HSr.A1K(enumC34131dQ, AbstractC36435HSq.A0q(c42026Ju5.A0A), editorToolsIcon);
                            editorToolsIcon.A0J(-1);
                            return;
                        }
                        EditorToolsIcon editorToolsIcon2 = c42026Ju5.A0Z;
                        Integer numValueOf = C42026Ju5.A04(c42026Ju5.A04, c42026Ju5) ? Integer.valueOf(C0CS.A00(editorToolsIcon2.getContext(), 28.0f)) : null;
                        C53F c53fA01 = EditorToolsIcon.A0A;
                        if (numValueOf != null) {
                            C53G c53g = new C53G(c53fA01);
                            ((HTF) c53g).A07 = C8AF.A00(numValueOf.intValue());
                            c53fA01 = HTG.A01(InterfaceC84623wX.A02, c53g);
                        }
                        Uri uriA04 = null;
                        try {
                            uriA04 = C0C4.A04(str);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        Map map = C08O.A03;
                        AbstractC1286864n.A00(uriA04, editorToolsIcon2.A04, new C158617cF(), c53fA01, AbstractC069208n.A01(EditorToolsIcon.class));
                    }
                }
            });
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return izp;
        } finally {
            AbstractC272018e.A0D();
        }
    }
}
