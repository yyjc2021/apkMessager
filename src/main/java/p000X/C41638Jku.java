package p000X;

import com.facebook.locationsharing.core.models.Address;
import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.locationsharing.core.models.LocationSharingPresenterState;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Jku */
/* loaded from: classes8.dex */
public final class C41638Jku {
    public int A00;
    public long A01;
    public Address A02;
    public LiveLocationSession A03;
    public Location A04;
    public Location A05;
    public ImmutableList A06;
    public ImmutableList A07;
    public ImmutableList A08;
    public ImmutableList A09;
    public ImmutableList A0A;
    public String A0B;
    public String A0C;
    public boolean A0D;

    public C41638Jku(InterfaceC44624Kzi interfaceC44624Kzi) {
        C2N6.A06(interfaceC44624Kzi);
        boolean z = interfaceC44624Kzi instanceof LocationSharingPresenterState;
        LocationSharingPresenterState locationSharingPresenterState = (LocationSharingPresenterState) interfaceC44624Kzi;
        if (z) {
            this.A06 = locationSharingPresenterState.A06;
            this.A04 = locationSharingPresenterState.A04;
            this.A01 = locationSharingPresenterState.A01;
            this.A03 = locationSharingPresenterState.A03;
            this.A02 = locationSharingPresenterState.A02;
            this.A0D = locationSharingPresenterState.A0D;
            this.A05 = locationSharingPresenterState.A05;
            this.A07 = locationSharingPresenterState.A07;
            this.A08 = locationSharingPresenterState.A08;
            this.A00 = locationSharingPresenterState.A00;
            this.A0B = locationSharingPresenterState.A0B;
            this.A09 = locationSharingPresenterState.A09;
            this.A0A = locationSharingPresenterState.A0A;
            this.A0C = locationSharingPresenterState.A0C;
            return;
        }
        ImmutableList immutableList = locationSharingPresenterState.A06;
        this.A06 = immutableList;
        C2N6.A07(immutableList, "addedSharerIds");
        this.A04 = locationSharingPresenterState.A04;
        this.A01 = locationSharingPresenterState.A01;
        this.A03 = locationSharingPresenterState.A03;
        this.A02 = locationSharingPresenterState.A02;
        this.A0D = locationSharingPresenterState.A0D;
        this.A05 = locationSharingPresenterState.A05;
        ImmutableList immutableList2 = locationSharingPresenterState.A07;
        this.A07 = immutableList2;
        C2N6.A07(immutableList2, "pointsOfInterest");
        ImmutableList immutableList3 = locationSharingPresenterState.A08;
        this.A08 = immutableList3;
        C2N6.A07(immutableList3, "removedSharerIds");
        this.A00 = locationSharingPresenterState.A00;
        this.A0B = locationSharingPresenterState.A0B;
        ImmutableList immutableList4 = locationSharingPresenterState.A09;
        this.A09 = immutableList4;
        C2N6.A07(immutableList4, "sharers");
        ImmutableList immutableList5 = locationSharingPresenterState.A0A;
        this.A0A = immutableList5;
        C2N6.A07(immutableList5, "updatedSharerIds");
        String str = locationSharingPresenterState.A0C;
        this.A0C = str;
        C2N6.A07(str, "userId");
    }

    public C41638Jku() {
        this.A06 = ImmutableList.m410of();
        this.A07 = ImmutableList.m410of();
        this.A08 = ImmutableList.m410of();
        this.A00 = -1;
        this.A09 = ImmutableList.m410of();
        this.A0A = ImmutableList.m410of();
        this.A0C = "";
    }
}
