package p000X;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.Collection;
import java.util.List;

/* renamed from: X.Glv */
/* loaded from: classes7.dex */
public final class C35181Glv implements InterfaceC44275Ktw {
    public final C273418w A00;
    public final Context A01;
    public final Geocoder A02;

    public C35181Glv() {
        Context contextA0D = C18N.A0D();
        this.A01 = contextA0D;
        this.A00 = AbstractC165607oQ.A0O();
        this.A02 = new Geocoder(contextA0D);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0011  */
    @Override // p000X.InterfaceC44275Ktw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ListenableFuture ATN(Location location, String str, String str2) throws IOException {
        ImmutableList immutableListM410of;
        List<Address> fromLocationName;
        if (str == null || str.length() == 0) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            try {
                fromLocationName = this.A02.getFromLocationName(str, 15);
            } catch (IOException e) {
                C18960nH.A0Q("EncryptedLocationSharePlacesFetcher", e, "error while mapping location to address");
                C273418w.A06(this.A00).softReport("EncryptedLocationSharePlacesFetcher", "Could not map location to address", e);
                fromLocationName = null;
            }
            if (fromLocationName != null) {
                immutableListM410of = ImmutableList.copyOf((Collection) fromLocationName);
            }
        }
        return ECF.A18(immutableListM410of);
    }
}
