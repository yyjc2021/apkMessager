package p000X;

import com.facebook.ipc.composer.model.richtext.ComposerRichTextStyle;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class GQi {
    public ImmutableList A00;

    private final ImmutableList A00() {
        ArrayList arrayListA0t;
        ImmutableList immutableListA03 = A03(0);
        if (immutableListA03 != null) {
            arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it = immutableListA03.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                ComposerRichTextStyle composerRichTextStyle = (ComposerRichTextStyle) next;
                C24750yX.A0F(composerRichTextStyle);
                C24750yX.A0G(composerRichTextStyle, 0);
                String str = composerRichTextStyle.A0O;
                C24750yX.A0C(str);
                if (!AbstractC18130li.A0V(str, "album_art_", false)) {
                    arrayListA0t.add(next);
                }
            }
        } else {
            arrayListA0t = null;
        }
        return ImmutableList.copyOf((Collection) arrayListA0t);
    }

    public static final boolean A01(GQi gQi, int i) {
        ImmutableList immutableList = gQi.A00;
        return immutableList != null && !immutableList.isEmpty() && i >= 0 && i < immutableList.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ComposerRichTextStyle A02(int i, int i2) {
        if (!A01(this, i)) {
            return null;
        }
        ImmutableList immutableList = this.A00;
        if (immutableList == null) {
            throw AnonymousClass001.A0O();
        }
        ImmutableList immutableList2 = ((GCS) immutableList.get(i)).A01;
        C24750yX.A0C(immutableList2);
        return (ComposerRichTextStyle) AbstractC12100Xa.A0a(immutableList2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ImmutableList A03(int i) {
        if (!A01(this, i)) {
            return null;
        }
        ImmutableList immutableList = this.A00;
        if (immutableList != null) {
            return ((GCS) immutableList.get(i)).A01;
        }
        throw AnonymousClass001.A0O();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A04(ComposerRichTextStyle composerRichTextStyle) {
        ImmutableList immutableListA02;
        ImmutableList immutableList = this.A00;
        if (immutableList == null || immutableList.isEmpty()) {
            return false;
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ImmutableList immutableList2 = this.A00;
        if (immutableList2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        GCS gcs = (GCS) immutableList2.get(0);
        C2N6.A06(gcs);
        if (gcs == null) {
            throw AnonymousClass001.A0R("mCollectionCategories");
        }
        ImmutableList immutableList3 = gcs.A00;
        String str = gcs.A02;
        if (composerRichTextStyle == null) {
            immutableListA02 = A00();
            if (immutableListA02 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            builder.add((Object) composerRichTextStyle);
            ImmutableList immutableListA00 = A00();
            if (immutableListA00 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            immutableListA02 = C1C4.A02(builder, immutableListA00);
        }
        C2N6.A07(immutableListA02, "styles");
        this.A00 = ECF.A14(builderA0x, new GCS(immutableList3, immutableListA02, str));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A05(String str) {
        if (!A01(this, 0) || str == null) {
            return false;
        }
        ImmutableList immutableList = this.A00;
        if (immutableList == null) {
            throw AnonymousClass001.A0O();
        }
        C4GG c4ggA0m = ECI.A0m(((GCS) immutableList.get(0)).A01);
        while (c4ggA0m.hasNext()) {
            if (str.equals(((ComposerRichTextStyle) c4ggA0m.next()).A0O)) {
                return true;
            }
        }
        return false;
    }
}
