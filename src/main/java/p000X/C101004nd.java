package p000X;

import com.facebook.user.model.WorkUserForeignEntityInfo;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.Iterator;

/* renamed from: X.4nd */
/* loaded from: classes4.dex */
public final class C101004nd {
    public final InterfaceC17960lN A00 = (InterfaceC17960lN) C272118f.A01(131160);
    public final C47P A01 = (C47P) C272118f.A01(98421);

    @NeverInline
    public C101004nd() {
    }

    public static WorkUserForeignEntityInfo A00(String str) {
        if (AbstractC29281Ij.A0A(str)) {
            return null;
        }
        try {
            return (WorkUserForeignEntityInfo) C37991kY.A00().A0N(new AbstractC64452vz<WorkUserForeignEntityInfo>() { // from class: X.7MH
            }, str);
        } catch (IOException e) {
            throw C18N.A0r("Unexpected deserialization exception", e);
        }
    }

    public static PicSquare A01(AbstractC38141kx abstractC38141kx) {
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = abstractC38141kx.iterator();
        while (it.hasNext()) {
            AbstractC38141kx abstractC38141kx2 = (AbstractC38141kx) it.next();
            builder.add((Object) new PicSquareUrlWithSize(AbstractC93754aD.A02(abstractC38141kx2, "size"), AbstractC93754aD.A0r(abstractC38141kx2, "url")));
        }
        return new PicSquare(builder.build());
    }
}
