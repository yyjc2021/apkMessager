package p000X;

import android.webkit.ConsoleMessage;

/* renamed from: X.Mio, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract /* synthetic */ class AbstractC47479Mio {
    public static final /* synthetic */ int[] A00;

    static {
        int[] iArr = new int[ConsoleMessage.MessageLevel.values().length];
        A00 = iArr;
        try {
            iArr[ConsoleMessage.MessageLevel.LOG.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
    }
}
