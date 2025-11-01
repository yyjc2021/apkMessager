package p000X;

import com.facebook.messaging.montage.model.MontageUser;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GIV {
    public int A00;
    public MontageUser A01;
    public String A02;

    public GIV(MontageUser montageUser, int i) {
        this.A00 = i;
        this.A01 = montageUser;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A00(MontageUser montageUser, List list, int i) {
        list.add(new GIV(montageUser, i));
    }
}
