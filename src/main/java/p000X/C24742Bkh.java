package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bkh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24742Bkh extends C1H4 {
    public long A00;
    public long A01;
    public FbUserSession A02;
    public PlayerOrigin A03;
    public AbstractC1521779z A04;
    public String A05;
    public String A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29503Dtg.A00);
        String str = this.A06;
        String str2 = this.A05;
        C2JI.A00(c479229a, C29679DwY.A00(this, c1075453gA00, 36), new Object[]{str, str2, Long.valueOf(this.A01), Long.valueOf(this.A00)});
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C29978E3t.A00(c1075453gA00, this, 20));
        C6J9 c6j9A01 = NotesMusicGrootComponent$Companion.A01(this.A02, str, str2);
        C29Y c29y = C29X.A02;
        C29X c29xA0Y = AbstractC165627oS.A0Y(null, C0RG.A01, function1A01);
        C41681s6 c41681s6 = c479229a.A06;
        return AbstractC165607oQ.A0Y(new C9OB(this.A03, c6j9A01, this.A04, false, this.A07), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0Y);
    }
}
