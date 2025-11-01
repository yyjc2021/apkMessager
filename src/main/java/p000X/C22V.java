package p000X;

import java.util.concurrent.CancellationException;

/* renamed from: X.22V */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class C22V {
    public static final Object A00(C463021w c463021w, CancellationException cancellationException) {
        if (!(cancellationException instanceof AbstractC79343mQ)) {
            throw cancellationException;
        }
        AbstractC79343mQ abstractC79343mQ = (AbstractC79343mQ) cancellationException;
        if (abstractC79343mQ.raise == c463021w) {
            return abstractC79343mQ.raised;
        }
        throw cancellationException;
    }
}
