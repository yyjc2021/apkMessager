package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EIO {
    public static final /* synthetic */ EIO A00 = new EIO();

    public static final ImmutableList A00(ImmutableList immutableList) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            String str = (String) c4ggA0e.next();
            C24750yX.A0F(str);
            builderA0x.add((Object) Long.valueOf(Long.parseLong(str)));
        }
        return C1C4.A01(builderA0x);
    }
}
