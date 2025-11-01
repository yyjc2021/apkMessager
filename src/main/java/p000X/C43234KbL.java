package p000X;

import com.facebook.presence.note.music.musicpicker.model.MusicData;
import kotlin.jvm.functions.Function3;

/* renamed from: X.KbL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43234KbL implements C0RO, Function3 {

    /* renamed from: $t */
    public final int f2477$t;
    public final Object A00;
    public final Object A01;

    public C43234KbL(C42041JuR c42041JuR, C42349K4c c42349K4c, int i) {
        this.f2477$t = i;
        this.A00 = c42349K4c;
        this.A01 = c42041JuR;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C42349K4c c42349K4c = (C42349K4c) this.A00;
        C42041JuR c42041JuR = (C42041JuR) this.A01;
        c42041JuR.A0g();
        c42041JuR.A0s((MusicData) obj, ((Number) obj2).longValue(), C42349K4c.A01(c42349K4c));
        return C0Es.A00;
    }
}
