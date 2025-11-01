package p000X;

import com.mapbox.mapboxsdk.constants.MapboxConstants;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TM9 {
    public int A00;
    public final C56373S3s A01;

    public TM9(int i) {
        this.A00 = MapboxConstants.ANIMATION_DURATION;
        C56373S3s c56373S3s = AbstractC57733SuH.A00;
        this.A01 = new C56373S3s(6);
    }

    public S41 A00(Object obj, int i) {
        U7H u7h = T9I.A01;
        S41 s41 = new S41();
        s41.A01 = obj;
        s41.A00 = u7h;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01.A06(i, s41);
        return s41;
    }

    public TM9() {
        this(0);
    }
}
