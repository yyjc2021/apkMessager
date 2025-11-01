package p000X;

import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;
import java.util.Timer;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DnW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29123DnW extends C0RQ implements Function0 {
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final boolean A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29123DnW(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, boolean z) {
        super(0);
        this.A04 = obj;
        this.A00 = obj2;
        this.A06 = z;
        this.A01 = obj3;
        this.A02 = obj4;
        this.A05 = obj5;
        this.A03 = obj6;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C1075453g c1075453g = (C1075453g) this.A04;
        AbstractC22359AkK.A1N(c1075453g);
        C2JG c2jg = (C2JG) this.A00;
        MusicData musicData = (MusicData) c2jg.A00();
        if (musicData != null) {
            NotesMusicGrootComponent$Companion.A02(musicData);
        }
        boolean z = this.A06;
        C2JG c2jg2 = (C2JG) this.A01;
        c2jg2.A02();
        if (z) {
            c2jg.A03(null);
        } else {
            c2jg.A03(this.A02);
            AbstractC22355AkG.A1N(c1075453g);
            Timer timer = (Timer) AbstractC22352AkD.A0m(c1075453g);
            C25114Bqh c25114Bqh = (C25114Bqh) this.A05;
            long j = c25114Bqh.A00;
            if (j < 0) {
                j = 0;
            }
            timer.schedule(new C28980Djy(c2jg, c2jg2, c25114Bqh), j);
        }
        C81443qI c81443qI = (C81443qI) this.A03;
        C2KO c2ko = C2KO.A0h;
        C25114Bqh c25114Bqh2 = (C25114Bqh) this.A05;
        EnumC131656Hr enumC131656Hr = c25114Bqh2.A02;
        C2KS c2ks = C2KS.A0V;
        C81443qI.A03(z ? EnumC81693qi.A1N : EnumC81693qi.A1O, c25114Bqh2.A01, enumC131656Hr, c2ko, c2ks, c81443qI, null, Long.valueOf(((MusicData) this.A02).A01));
        return C0Es.A00;
    }
}
