package p000X;

import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.3LE */
/* loaded from: classes2.dex */
public final class C3LE {
    public static final C68543Az A00;
    public static final FV2 A01;

    static {
        ImmutableList immutableListA0c = C18N.A0c();
        FV2 fv2 = new FV2();
        fv2.A01 = immutableListA0c;
        fv2.A00 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = fv2;
        ImmutableList immutableListA0c2 = C18N.A0c();
        C68543Az c68543Az = new C68543Az();
        c68543Az.A01 = immutableListA0c2;
        c68543Az.A00 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c68543Az;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final FV2 A00(ImmutableList immutableList, long j) {
        ImmutableList immutableListBuild;
        int iIndexOf = 0;
        C24750yX.A0G(immutableList, 0);
        int size = immutableList.size();
        int size2 = immutableList.size();
        int i = 0;
        while (true) {
            if (i >= size2) {
                break;
            }
            if (((MontageBucketPreview) immutableList.get(i)).A03.A00 != j) {
                i++;
            } else if (i >= 0) {
                Preconditions.checkPositionIndex(i, size);
                MontageBucketPreview montageBucketPreview = (MontageBucketPreview) immutableList.get(i);
                boolean z = montageBucketPreview.A0D;
                ImmutableList.Builder builder = ImmutableList.builder();
                if (z) {
                    builder.add((Object) montageBucketPreview);
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    ImmutableList.Builder builder3 = ImmutableList.builder();
                    int size3 = immutableList.size();
                    for (int i2 = 0; i2 < size3; i2++) {
                        MontageBucketPreview montageBucketPreview2 = (MontageBucketPreview) immutableList.get(i2);
                        if (!montageBucketPreview2.A0D) {
                            if (montageBucketPreview2.A0B) {
                                builder2.add((Object) montageBucketPreview2);
                            } else {
                                builder3.add((Object) montageBucketPreview2);
                            }
                        }
                    }
                    ImmutableList immutableListBuild2 = builder2.build();
                    if (immutableListBuild2.isEmpty()) {
                        immutableListBuild2 = builder3.build();
                    }
                    immutableListBuild = C1C4.A02(builder, immutableListBuild2);
                    C24750yX.A0F(immutableListBuild);
                    C24750yX.A0G(immutableListBuild, 1);
                } else {
                    MontageBucketPreview montageBucketPreview3 = null;
                    for (int i3 = 0; i3 < size; i3++) {
                        MontageBucketPreview montageBucketPreview4 = (MontageBucketPreview) immutableList.get(i3);
                        if (i3 != 0 || !montageBucketPreview4.A0D) {
                            builder.add((Object) montageBucketPreview4);
                            if (C24750yX.areEqual(montageBucketPreview4.A03, montageBucketPreview.A03)) {
                                montageBucketPreview3 = montageBucketPreview4;
                            }
                        }
                    }
                    immutableListBuild = builder.build();
                    iIndexOf = immutableListBuild.indexOf(montageBucketPreview3);
                    Preconditions.checkElementIndex(iIndexOf, immutableListBuild.size(), "Initial item missing from play queue");
                }
                FV2 fv2 = new FV2();
                fv2.A01 = immutableListBuild;
                fv2.A00 = iIndexOf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return fv2;
            }
        }
        return A01;
    }
}
