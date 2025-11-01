package p000X;

import android.os.Parcelable;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fbservice.service.OperationResult;
import java.util.Collection;

/* renamed from: X.347, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass347 extends C682939k {
    public final OperationResult mPartialSucessOperationResult;

    public AnonymousClass347(Parcelable parcelable, Collection collection) {
        super(StringFormatUtil.formatStrLocaleSafe("Operation completed with partial results plus %d exceptions. Setting cause to first exception", Integer.valueOf(collection.size())), collection);
        this.mPartialSucessOperationResult = OperationResult.A05(parcelable);
    }
}
