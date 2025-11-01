package p000X;

import com.facebook.messaging.montage.logging.storyevent.MessengerStoryCreationLoggerData;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import kotlin.jvm.functions.Function3;

/* renamed from: X.KbK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43233KbK implements C0RO, Function3 {

    /* renamed from: $t */
    public final int f2476$t;
    public final Object A00;

    public C43233KbK(Object obj, int i) {
        this.f2476$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        if (this.f2476$t != 0) {
            C42349K4c c42349K4c = (C42349K4c) this.A00;
            MusicData musicData = (MusicData) obj;
            C41951JsL c41951JsLA0l = AbstractC36437HSs.A0l(c42349K4c);
            C6HV c6hv = c42349K4c.A1D.A0A;
            C41951JsL.A01(c41951JsLA0l, c6hv).A01(null, C2KN.A0T, C2KO.A16, C2KS.A0V, c6hv, new MessengerStoryCreationLoggerData(Long.valueOf(musicData.A01), null, null, null));
            C42349K4c.A06(c42349K4c.A11, c42349K4c, musicData, ((Number) obj2).longValue());
            return C0Es.A00;
        }
        InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj2;
        AbstractC22352AkD.A1P(obj3);
        interfaceC10960Sg.DCf(-1415685722);
        UBY uby = (UBY) this.A00;
        boolean zAEg = interfaceC10960Sg.AEg(uby);
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        Object objA0G = C11000Sk.A0G(c11000Sk);
        if (zAEg || objA0G == C10950Sf.A00) {
            objA0G = new C58689Tb1(uby);
            C11000Sk.A0n(c11000Sk, objA0G);
        }
        interfaceC10960Sg.ARQ();
        return objA0G;
    }
}
