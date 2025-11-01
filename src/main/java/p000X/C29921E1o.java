package p000X;

import com.facebook.presence.note.music.musicpicker.model.MusicData;
import kotlin.jvm.functions.Function1;

/* renamed from: X.E1o, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29921E1o extends C0RQ implements Function1 {
    public static final C29921E1o A00 = new C29921E1o();

    public C29921E1o() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        MusicData musicData = (MusicData) obj;
        C24750yX.A0G(musicData, 0);
        return Long.valueOf(musicData.A01);
    }
}
