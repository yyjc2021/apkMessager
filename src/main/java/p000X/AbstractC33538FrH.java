package p000X;

import com.facebook.messaging.threadview.surfaceoptions.model.DismissConfig;
import redex.C$StoreFenceHelper;

/* renamed from: X.FrH, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33538FrH {
    public static final DismissConfig A00;

    static {
        DismissConfig dismissConfig = new DismissConfig();
        dismissConfig.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = dismissConfig;
    }
}
