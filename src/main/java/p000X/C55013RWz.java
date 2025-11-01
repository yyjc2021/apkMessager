package p000X;

import com.facebook.inspiration.audiosharing.model.AudioTranscriptionTokenParam;
import java.util.Comparator;

/* renamed from: X.RWz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55013RWz implements Comparator {
    public static final C55013RWz A00 = new C55013RWz();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        AudioTranscriptionTokenParam audioTranscriptionTokenParam = (AudioTranscriptionTokenParam) obj;
        AudioTranscriptionTokenParam audioTranscriptionTokenParam2 = (AudioTranscriptionTokenParam) obj2;
        C24750yX.A0I(audioTranscriptionTokenParam, audioTranscriptionTokenParam2);
        return C24750yX.A00(audioTranscriptionTokenParam.A01, audioTranscriptionTokenParam2.A01);
    }
}
