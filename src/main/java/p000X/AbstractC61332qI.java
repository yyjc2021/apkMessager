package p000X;

import com.google.common.base.Preconditions;
import org.apache.http.HttpRequest;

/* renamed from: X.2qI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC61332qI {
    public static void A00(HttpRequest httpRequest, long j) {
        if (httpRequest != null) {
            httpRequest.getParams().setLongParameter("fb_request_creation_time", j);
        } else {
            Preconditions.checkNotNull(httpRequest);
            throw C0RU.createAndThrow();
        }
    }
}
