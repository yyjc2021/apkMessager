package p000X;

import java.io.File;

/* renamed from: X.JBo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40371JBo {
    public static void A00(File file) {
        String parent = file.getParent();
        if (parent == null) {
            throw AnonymousClass001.A0H(AbstractC10760Rg.A0k("parent file of ", file.getPath(), AbstractC44809L6o.A00(74)));
        }
        File fileA0G = AnonymousClass001.A0G(parent);
        if (!fileA0G.exists() && !fileA0G.mkdirs()) {
            throw AnonymousClass001.A0H(AbstractC10760Rg.A0Z("Could not create path for file: ", file.getAbsolutePath()));
        }
    }
}
