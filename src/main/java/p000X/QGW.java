package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QGW {
    public boolean supportsFastOffset = false;

    public QGW() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
