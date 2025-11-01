package p000X;

import android.content.Context;
import com.facebook.qe.schema.SchemaFactory;
import java.io.File;
import redex.C$StoreFenceHelper;

/* renamed from: X.3EU */
/* loaded from: classes2.dex */
public abstract class C3EU {
    /* JADX WARN: Removed duplicated region for block: B:32:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00() throws Throwable {
        boolean z;
        boolean z2;
        Context contextA0D = C18N.A0D();
        C46H c46h = (C46H) C272118f.A01(131136);
        AbstractC272018e.A08(C18N.A0D(), null, 69511);
        AbstractC272018e.A05(69512);
        AbstractC272018e.A05(69510);
        C272118f.A01(66298);
        int iIntValue = ((A0M) C17L.A03(69375, C272518j.A01(), null)).A00.intValue();
        C271818c c271818cA00 = iIntValue != -1 ? C271818c.A00(iIntValue) : null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (c271818cA00 != null) {
            c271818cA00.get();
        }
        C272118f.A01(65727);
        C17890lF c17890lFA00 = C17890lF.A00();
        C24750yX.A0C(c17890lFA00);
        boolean z3 = !c17890lFA00.A05();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        File fileAZS = c46h.AZS(500064992);
        AnonymousClass066.A04(fileAZS.isAbsolute());
        if (fileAZS.exists()) {
            z = fileAZS.isAbsolute();
        }
        AnonymousClass066.A04(z);
        File fileAZS2 = c46h.AZS(448327506);
        AnonymousClass066.A04(fileAZS2.isAbsolute());
        if (fileAZS2.exists()) {
            z2 = fileAZS2.isAbsolute();
        }
        AnonymousClass066.A04(z2);
        SchemaFactory.newSessionedSchemaInstance(contextA0D);
        SchemaFactory.newSessionlessSchemaInstance(contextA0D);
        AnonymousClass066.A00(Boolean.valueOf(z3));
        AnonymousClass066.A00(null);
        throw C0RU.createAndThrow();
    }
}
