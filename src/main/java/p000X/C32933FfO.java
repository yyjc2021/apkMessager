package p000X;

import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.FfO, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32933FfO {
    public C2B8 A00;
    public FLI A01;
    public ImmutableSet A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public String toString() {
        MoreObjects.ToStringHelper toStringHelper = new MoreObjects.ToStringHelper("DataSourcesConfigurationCreatorInput");
        toStringHelper.add("app", this.A01);
        toStringHelper.add("searchSurface", this.A00);
        toStringHelper.add("isEmployee", this.A03);
        toStringHelper.add("shouldExcludeXacResults", this.A04);
        toStringHelper.add("selectedUsersFbIds", this.A02);
        toStringHelper.add("shouldShowCommunityChatThreadsResults", this.A05);
        return toStringHelper.toString();
    }
}
