package p000X;

import java.util.concurrent.CancellationException;

/* renamed from: X.3mQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC79343mQ extends CancellationException {
    public final C4DE raise;
    public final Object raised;

    public AbstractC79343mQ(C4DE c4de, Object obj) {
        super("kotlin.coroutines.cancellation.CancellationException should never get swallowed. Always re-throw it if captured.This swallows the exception of Arrow's Raise, and leads to unexpected behavior.When working with Arrow prefer Either.catch or arrow.core.raise.catch to automatically rethrow CancellationException.");
        this.raised = obj;
        this.raise = c4de;
    }
}
