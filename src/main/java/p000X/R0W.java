package p000X;

import android.net.Uri;
import android.util.Log;
import java.lang.reflect.Constructor;
import java.util.List;

/* loaded from: classes10.dex */
public final class R0W implements InterfaceC56065RvF {
    public final /* synthetic */ C132016Je A00;
    public final /* synthetic */ C6K3 A01;

    public R0W(C132016Je c132016Je, C6K3 c6k3) {
        this.A01 = c6k3;
        this.A00 = c132016Je;
    }

    @Override // p000X.InterfaceC56065RvF
    public InterfaceC164687mb[] AKK() throws NoSuchMethodException, SecurityException {
        String str;
        InterfaceC164687mb[] interfaceC164687mbArr;
        C6OH c6oh;
        try {
            Constructor<?> constructor = Class.forName("androidx.media3.extractor.mp3.Mp3Extractor").getConstructor(null);
            if (this.A01.A0E.enableMp3Mp4ExtractorLogic) {
                C131986Jb c131986Jb = this.A00.A0R;
                Uri uri = c131986Jb.A06;
                if (uri != null && uri.getLastPathSegment() != null && c131986Jb.A06.getLastPathSegment().endsWith(".mp3")) {
                    return new InterfaceC164687mb[]{(InterfaceC164687mb) constructor.newInstance(null)};
                }
                interfaceC164687mbArr = new InterfaceC164687mb[2];
                interfaceC164687mbArr[0] = (InterfaceC164687mb) constructor.newInstance(null);
                c6oh = new C6OH();
            } else {
                C131986Jb c131986Jb2 = this.A00.A0R;
                List list = c131986Jb2.A0M;
                if ((list == null || !list.contains("undefined")) && ((str = c131986Jb2.A0I) == null || !str.equals("undefined"))) {
                    return new InterfaceC164687mb[]{(InterfaceC164687mb) constructor.newInstance(null)};
                }
                interfaceC164687mbArr = new InterfaceC164687mb[2];
                interfaceC164687mbArr[0] = (InterfaceC164687mb) constructor.newInstance(null);
                c6oh = new C6OH();
            }
            interfaceC164687mbArr[1] = c6oh;
            return interfaceC164687mbArr;
        } catch (Exception e) {
            Log.e("HeroExo2VodInitHelper", "Error while creating Mp3/Mp4 Extractor(s)", e);
            throw AnonymousClass001.A0U(e);
        }
    }
}
