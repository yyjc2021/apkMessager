package p000X;

import org.apache.http.client.HttpResponseException;

/* renamed from: X.OqI, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51317OqI {
    public int A00;
    public final OqL A01;

    public C51317OqI(OqL oqL) {
        C24750yX.A0G(oqL, 1);
        this.A01 = oqL;
    }

    public final void A00(Exception exc) {
        if ((exc instanceof HttpResponseException) && ((HttpResponseException) exc).getStatusCode() == 418) {
            this.A00++;
        }
    }
}
