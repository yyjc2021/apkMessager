package p000X;

import com.facebook.locationsharing.core.models.Location;
import com.google.common.util.concurrent.SettableFuture;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Gbu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34583Gbu implements InterfaceC36416HRw {
    public final /* synthetic */ Location A00;
    public final /* synthetic */ C32184F4j A01;
    public final /* synthetic */ SettableFuture A02;
    public final /* synthetic */ String A03;

    public C34583Gbu(Location location, C32184F4j c32184F4j, SettableFuture settableFuture, String str) {
        this.A01 = c32184F4j;
        this.A03 = str;
        this.A00 = location;
        this.A02 = settableFuture;
    }

    @Override // p000X.HRT
    public void onError(Throwable th) {
        C18960nH.A0H("ShareCurrentPinnedLocationRequestHandler", "Failed to send pinned location message", th);
        GSH.A02(FN3.A0T, this.A02);
    }

    @Override // p000X.InterfaceC36416HRw
    public void onSuccess() throws JSONException {
        String str = this.A03;
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("success", true);
            jSONObjectA15.put("message", AbstractC10760Rg.A0Z("Current pinned location shared with ", str));
            Location location = this.A00;
            jSONObjectA15.put(com.facebook.location.platform.api.Location.LATITUDE, location.A00);
            jSONObjectA15.put("longitude", location.A01);
            this.A02.set(GSH.success(jSONObjectA15.toString()));
        } catch (JSONException e) {
            C18960nH.A0H("ShareCurrentPinnedLocationRequestHandler", "Error creating JSON response", e);
            GSH.A02(FN3.A0U, this.A02);
        }
    }
}
