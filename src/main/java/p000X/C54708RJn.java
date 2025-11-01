package p000X;

import android.util.Pair;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.io.Serializable;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.RJn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54708RJn implements Serializable {
    public static final long serialVersionUID = -4973307892907888099L;
    public String mCacheName;
    public String mEvictionReason;
    public String mKey;
    public long mLength;
    public long mNewLength;
    public long mNewPosition;
    public EnumC52179Pek mOperation;
    public long mPosition;
    public String mRequestType;
    public String mSourceModule;
    public String mSubOrigin = null;
    public String mStreamType = null;
    public long mRequestedRangeStart = 0;
    public long mRequestedRangeEnd = 0;
    public long mCachedRangeStart = 0;
    public long mCachedRangeEnd = 0;
    public String mContentType = null;
    public long mTimestamp = System.currentTimeMillis();
    public String mAssetUrl = null;
    public String mPrefetchTag = XplatRemoteAsset.UNKNOWN;
    public String mPrefetchModule = XplatRemoteAsset.UNKNOWN;
    public boolean mIsSecondPhasePrefetch = false;

    public C54708RJn(EnumC52179Pek enumC52179Pek, String str, String str2, String str3, String str4, String str5, long j, long j2, long j3, long j4) {
        this.mOperation = enumC52179Pek;
        this.mCacheName = str;
        this.mSourceModule = str2;
        this.mRequestType = str3;
        this.mKey = str4;
        this.mPosition = j;
        this.mLength = j2;
        this.mNewPosition = j3;
        this.mNewLength = j4;
        this.mEvictionReason = str5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        Locale locale;
        Object[] objArr;
        String str;
        EnumC52179Pek enumC52179Pek = this.mOperation;
        switch (enumC52179Pek) {
            case SPAN_ADDED:
            case SPAN_REMOVED:
                locale = Locale.US;
                String str2 = this.mSourceModule;
                String str3 = this.mRequestType;
                String strName = enumC52179Pek.name();
                String str4 = this.mPrefetchTag;
                String str5 = this.mKey;
                long j = this.mPosition;
                objArr = new Object[]{str2, str3, strName, str4, str5, Long.valueOf(j), Long.valueOf(j + this.mLength)};
                str = "[%s][%s][%s][%s] - %s [%d, %d] - [%s]";
                break;
            case SPAN_TOUCHED:
                long j2 = this.mPosition;
                long j3 = this.mNewPosition;
                if (j2 == j3) {
                    long j4 = this.mLength;
                    if (j4 != this.mNewLength) {
                        locale = Locale.US;
                        objArr = new Object[]{this.mKey, Long.valueOf(j2), Long.valueOf(j2 + this.mLength), Long.valueOf(j3), Long.valueOf(j3 + this.mNewLength)};
                        str = "[SPAN_TOUCHED] - %s [%d, %d],[%d,%d]";
                        break;
                    } else {
                        locale = Locale.US;
                        objArr = new Object[]{this.mKey, Long.valueOf(j2), Long.valueOf(j2 + j4)};
                        str = "[SPAN HIT] - %s [%d, %d]";
                        break;
                    }
                }
            case CACHE_PARTIAL_HIT:
            case CACHE_PARTIAL_MISS:
            case CACHE_HIT:
            case CACHE_MISS:
                locale = Locale.US;
                objArr = new Object[]{this.mRequestType, enumC52179Pek, Pair.create(Long.valueOf(this.mRequestedRangeStart), Long.valueOf(this.mRequestedRangeEnd)), Pair.create(Long.valueOf(this.mCachedRangeStart), Long.valueOf(this.mCachedRangeEnd))};
                str = "[%s][%s] Requested %s, cached %s";
                break;
            default:
                return "Unknown. Err-roar";
        }
        return String.format(locale, str, objArr);
    }
}
