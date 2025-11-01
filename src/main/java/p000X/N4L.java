package p000X;

import android.content.ContentResolver;
import com.facebook.inject.FbInjector;
import java.util.Arrays;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class N4L {
    public static final C46960MYe A00() {
        C28291Dn c28291Dn = (C28291Dn) C272118f.A01(131200);
        LZJ lzj = (LZJ) C272118f.A01(132368);
        C46960MYe c46960MYe = new C46960MYe();
        c46960MYe.A01 = c28291Dn;
        c46960MYe.A00 = lzj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46960MYe;
    }

    public static final C47915MqQ A01() {
        ContentResolver contentResolver = (ContentResolver) C28231Dh.A01(FbInjector.A00(), 131205);
        List listAsList = Arrays.asList(AnonymousClass001.A1U(C272118f.A01(131142)) ? new String[]{"com.facebook.work"} : new String[]{"com.facebook.katana", "com.facebook.lite"});
        C47915MqQ c47915MqQ = new C47915MqQ();
        c47915MqQ.A00 = contentResolver;
        c47915MqQ.A01 = listAsList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c47915MqQ;
    }
}
