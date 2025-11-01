package com.mapbox.mapboxsdk.maps;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.camera.CameraPosition;
import com.mapbox.mapboxsdk.utils.BitmapUtils;
import java.util.Arrays;
import p000X.AbstractC36438HSt;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50867Og2;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.AnonymousClass085;
import p000X.C18O;
import p000X.C18P;

/* loaded from: classes10.dex */
public class MapboxMapOptions implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: com.mapbox.mapboxsdk.maps.MapboxMapOptions.1
        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            MapboxMapOptions mapboxMapOptions = new MapboxMapOptions(parcel);
            synchronized (AnonymousClass085.A00) {
            }
            return mapboxMapOptions;
        }

        @Override // android.os.Parcelable.Creator
        public MapboxMapOptions[] newArray(int i) {
            return new MapboxMapOptions[i];
        }

        @Override // android.os.Parcelable.Creator
        public MapboxMapOptions createFromParcel(Parcel parcel) {
            return new MapboxMapOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object[] newArray(int i) {
            return new MapboxMapOptions[i];
        }
    };
    public static final float FOUR_DP = 4.0f;
    public static final int LIGHT_GRAY = -988703;
    public static final float NINETY_TWO_DP = 92.0f;
    public static final int UNDEFINED_COLOR = -1;
    public String apiBaseUri;
    public boolean attributionEnabled;
    public int attributionGravity;
    public int[] attributionMargins;
    public int attributionTintColor;
    public CameraPosition cameraPosition;
    public boolean compassEnabled;
    public int compassGravity;
    public Drawable compassImage;
    public int[] compassMargins;
    public boolean crossSourceCollisions;
    public boolean debugActive;
    public boolean doubleTapGesturesEnabled;
    public boolean fadeCompassFacingNorth;
    public int foregroundLoadColor;
    public String localIdeographFontFamily;
    public boolean logoEnabled;
    public int logoGravity;
    public int[] logoMargins;
    public double maxZoom;
    public double minZoom;
    public float pixelRatio;
    public boolean prefetchesTiles;
    public boolean quickZoomGesturesEnabled;
    public boolean rotateGesturesEnabled;
    public boolean scrollGesturesEnabled;
    public boolean textureMode;
    public boolean tiltGesturesEnabled;
    public boolean translucentTextureSurface;
    public boolean zMediaOverlay;
    public boolean zoomGesturesEnabled;

    public MapboxMapOptions(Parcel parcel) {
        AbstractC50867Og2.A12(this);
        this.zMediaOverlay = false;
        this.localIdeographFontFamily = "sans-serif";
        this.crossSourceCollisions = true;
        this.cameraPosition = (CameraPosition) C18O.A07(parcel, CameraPosition.class);
        this.debugActive = AbstractC93754aD.A1V(parcel);
        this.compassEnabled = AbstractC93754aD.A1V(parcel);
        this.compassGravity = parcel.readInt();
        this.compassMargins = parcel.createIntArray();
        this.fadeCompassFacingNorth = AbstractC93754aD.A1V(parcel);
        Bitmap bitmap = (Bitmap) parcel.readParcelable(C18O.A0Q(this));
        if (bitmap != null) {
            this.compassImage = new BitmapDrawable(bitmap);
        }
        this.logoEnabled = AbstractC93754aD.A1V(parcel);
        this.logoGravity = parcel.readInt();
        this.logoMargins = parcel.createIntArray();
        this.attributionEnabled = AbstractC93754aD.A1V(parcel);
        this.attributionGravity = parcel.readInt();
        this.attributionMargins = parcel.createIntArray();
        this.attributionTintColor = parcel.readInt();
        this.minZoom = parcel.readDouble();
        this.maxZoom = parcel.readDouble();
        this.rotateGesturesEnabled = AbstractC93754aD.A1V(parcel);
        this.scrollGesturesEnabled = AbstractC93754aD.A1V(parcel);
        this.tiltGesturesEnabled = AbstractC93754aD.A1V(parcel);
        this.zoomGesturesEnabled = AbstractC93754aD.A1V(parcel);
        this.doubleTapGesturesEnabled = AbstractC93754aD.A1V(parcel);
        this.quickZoomGesturesEnabled = AbstractC93754aD.A1V(parcel);
        this.apiBaseUri = parcel.readString();
        this.textureMode = AbstractC93754aD.A1V(parcel);
        this.translucentTextureSurface = AbstractC93754aD.A1V(parcel);
        this.prefetchesTiles = AbstractC93754aD.A1V(parcel);
        this.zMediaOverlay = parcel.readByte() != 0;
        this.localIdeographFontFamily = parcel.readString();
        this.pixelRatio = parcel.readFloat();
        this.foregroundLoadColor = parcel.readInt();
        this.crossSourceCollisions = parcel.readByte() != 0;
    }

    public static MapboxMapOptions createFromAttributes(Context context, AttributeSet attributeSet) {
        MapboxMapOptions mapboxMapOptions = new MapboxMapOptions();
        float fA05 = AbstractC36438HSt.A05(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0424R.styleable.mapbox_MapView, 0, 0);
        try {
            mapboxMapOptions.cameraPosition = new CameraPosition.Builder(typedArrayObtainStyledAttributes).build();
            mapboxMapOptions.apiBaseUri = typedArrayObtainStyledAttributes.getString(1);
            String string = typedArrayObtainStyledAttributes.getString(0);
            if (!TextUtils.isEmpty(string)) {
                mapboxMapOptions.apiBaseUri = string;
            }
            mapboxMapOptions.zoomGesturesEnabled = typedArrayObtainStyledAttributes.getBoolean(43, true);
            mapboxMapOptions.scrollGesturesEnabled = typedArrayObtainStyledAttributes.getBoolean(41, true);
            mapboxMapOptions.rotateGesturesEnabled = typedArrayObtainStyledAttributes.getBoolean(40, true);
            mapboxMapOptions.tiltGesturesEnabled = typedArrayObtainStyledAttributes.getBoolean(42, true);
            mapboxMapOptions.doubleTapGesturesEnabled = typedArrayObtainStyledAttributes.getBoolean(32, true);
            mapboxMapOptions.quickZoomGesturesEnabled = typedArrayObtainStyledAttributes.getBoolean(39, true);
            mapboxMapOptions.maxZoom = typedArrayObtainStyledAttributes.getFloat(7, 25.5f);
            mapboxMapOptions.minZoom = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
            mapboxMapOptions.compassEnabled = typedArrayObtainStyledAttributes.getBoolean(24, true);
            mapboxMapOptions.compassGravity = typedArrayObtainStyledAttributes.getInt(27, 8388661);
            float f = fA05 * 4.0f;
            mapboxMapOptions.compassMargins = new int[]{(int) typedArrayObtainStyledAttributes.getDimension(29, f), (int) typedArrayObtainStyledAttributes.getDimension(31, f), (int) typedArrayObtainStyledAttributes.getDimension(30, f), (int) typedArrayObtainStyledAttributes.getDimension(28, f)};
            mapboxMapOptions.fadeCompassFacingNorth = typedArrayObtainStyledAttributes.getBoolean(26, true);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(25);
            if (drawable == null) {
                drawable = context.getResources().getDrawable(2132411209, null);
            }
            mapboxMapOptions.compassImage = drawable;
            mapboxMapOptions.logoEnabled = typedArrayObtainStyledAttributes.getBoolean(33, true);
            mapboxMapOptions.logoGravity = typedArrayObtainStyledAttributes.getInt(34, 8388691);
            mapboxMapOptions.logoMargins = new int[]{(int) typedArrayObtainStyledAttributes.getDimension(36, f), (int) typedArrayObtainStyledAttributes.getDimension(38, f), (int) typedArrayObtainStyledAttributes.getDimension(37, f), (int) typedArrayObtainStyledAttributes.getDimension(35, f)};
            mapboxMapOptions.attributionTintColor = typedArrayObtainStyledAttributes.getColor(23, -1);
            mapboxMapOptions.attributionEnabled = typedArrayObtainStyledAttributes.getBoolean(17, true);
            mapboxMapOptions.attributionGravity = typedArrayObtainStyledAttributes.getInt(18, 8388691);
            mapboxMapOptions.attributionMargins = new int[]{(int) typedArrayObtainStyledAttributes.getDimension(20, 92.0f * fA05), (int) typedArrayObtainStyledAttributes.getDimension(22, f), (int) typedArrayObtainStyledAttributes.getDimension(21, f), (int) typedArrayObtainStyledAttributes.getDimension(19, f)};
            mapboxMapOptions.textureMode = typedArrayObtainStyledAttributes.getBoolean(15, false);
            mapboxMapOptions.translucentTextureSurface = typedArrayObtainStyledAttributes.getBoolean(16, false);
            mapboxMapOptions.prefetchesTiles = typedArrayObtainStyledAttributes.getBoolean(10, true);
            mapboxMapOptions.zMediaOverlay = typedArrayObtainStyledAttributes.getBoolean(11, false);
            mapboxMapOptions.localIdeographFontFamily = typedArrayObtainStyledAttributes.getString(13);
            mapboxMapOptions.pixelRatio = typedArrayObtainStyledAttributes.getFloat(14, 0.0f);
            mapboxMapOptions.foregroundLoadColor = typedArrayObtainStyledAttributes.getInt(12, LIGHT_GRAY);
            mapboxMapOptions.crossSourceCollisions = typedArrayObtainStyledAttributes.getBoolean(9, true);
            return mapboxMapOptions;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public MapboxMapOptions apiBaseUri(String str) {
        this.apiBaseUri = str;
        return this;
    }

    @Deprecated
    public MapboxMapOptions apiBaseUrl(String str) {
        this.apiBaseUri = str;
        return this;
    }

    public MapboxMapOptions attributionEnabled(boolean z) {
        this.attributionEnabled = z;
        return this;
    }

    public MapboxMapOptions attributionGravity(int i) {
        this.attributionGravity = i;
        return this;
    }

    public MapboxMapOptions attributionMargins(int[] iArr) {
        this.attributionMargins = iArr;
        return this;
    }

    public MapboxMapOptions attributionTintColor(int i) {
        this.attributionTintColor = i;
        return this;
    }

    public MapboxMapOptions camera(CameraPosition cameraPosition) {
        this.cameraPosition = cameraPosition;
        return this;
    }

    public MapboxMapOptions compassEnabled(boolean z) {
        this.compassEnabled = z;
        return this;
    }

    public MapboxMapOptions compassFadesWhenFacingNorth(boolean z) {
        this.fadeCompassFacingNorth = z;
        return this;
    }

    public MapboxMapOptions compassGravity(int i) {
        this.compassGravity = i;
        return this;
    }

    public MapboxMapOptions compassImage(Drawable drawable) {
        this.compassImage = drawable;
        return this;
    }

    public MapboxMapOptions compassMargins(int[] iArr) {
        this.compassMargins = iArr;
        return this;
    }

    public MapboxMapOptions crossSourceCollisions(boolean z) {
        this.crossSourceCollisions = z;
        return this;
    }

    public MapboxMapOptions debugActive(boolean z) {
        this.debugActive = z;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MapboxMapOptions doubleTapGesturesEnabled(boolean z) {
        this.doubleTapGesturesEnabled = z;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MapboxMapOptions mapboxMapOptions = (MapboxMapOptions) obj;
        if (this.debugActive != mapboxMapOptions.debugActive || this.compassEnabled != mapboxMapOptions.compassEnabled || this.fadeCompassFacingNorth != mapboxMapOptions.fadeCompassFacingNorth) {
            return false;
        }
        Drawable drawable = this.compassImage;
        Drawable drawable2 = mapboxMapOptions.compassImage;
        if (drawable != null) {
            if (!drawable.equals(drawable2)) {
                return false;
            }
        } else if (drawable2 != null) {
            return false;
        }
        if (this.compassGravity != mapboxMapOptions.compassGravity || this.logoEnabled != mapboxMapOptions.logoEnabled || this.logoGravity != mapboxMapOptions.logoGravity || this.attributionTintColor != mapboxMapOptions.attributionTintColor || this.attributionEnabled != mapboxMapOptions.attributionEnabled || this.attributionGravity != mapboxMapOptions.attributionGravity || Double.compare(mapboxMapOptions.minZoom, this.minZoom) != 0 || Double.compare(mapboxMapOptions.maxZoom, this.maxZoom) != 0 || this.rotateGesturesEnabled != mapboxMapOptions.rotateGesturesEnabled || this.scrollGesturesEnabled != mapboxMapOptions.scrollGesturesEnabled || this.tiltGesturesEnabled != mapboxMapOptions.tiltGesturesEnabled || this.zoomGesturesEnabled != mapboxMapOptions.zoomGesturesEnabled || this.doubleTapGesturesEnabled != mapboxMapOptions.doubleTapGesturesEnabled || this.quickZoomGesturesEnabled != mapboxMapOptions.quickZoomGesturesEnabled) {
            return false;
        }
        CameraPosition cameraPosition = this.cameraPosition;
        CameraPosition cameraPosition2 = mapboxMapOptions.cameraPosition;
        if (cameraPosition != null) {
            if (!cameraPosition.equals(cameraPosition2)) {
                return false;
            }
        } else if (cameraPosition2 != null) {
            return false;
        }
        if (!Arrays.equals(this.compassMargins, mapboxMapOptions.compassMargins) || !Arrays.equals(this.logoMargins, mapboxMapOptions.logoMargins)) {
            return false;
        }
        Arrays.equals(this.attributionMargins, mapboxMapOptions.attributionMargins);
        return false;
    }

    public MapboxMapOptions foregroundLoadColor(int i) {
        this.foregroundLoadColor = i;
        return this;
    }

    public String getApiBaseUri() {
        return this.apiBaseUri;
    }

    @Deprecated
    public String getApiBaseUrl() {
        return this.apiBaseUri;
    }

    public boolean getAttributionEnabled() {
        return this.attributionEnabled;
    }

    public int getAttributionGravity() {
        return this.attributionGravity;
    }

    public int[] getAttributionMargins() {
        return this.attributionMargins;
    }

    public int getAttributionTintColor() {
        return this.attributionTintColor;
    }

    public CameraPosition getCamera() {
        return this.cameraPosition;
    }

    public boolean getCompassEnabled() {
        return this.compassEnabled;
    }

    public boolean getCompassFadeFacingNorth() {
        return this.fadeCompassFacingNorth;
    }

    public int getCompassGravity() {
        return this.compassGravity;
    }

    public Drawable getCompassImage() {
        return this.compassImage;
    }

    public int[] getCompassMargins() {
        return this.compassMargins;
    }

    public boolean getCrossSourceCollisions() {
        return this.crossSourceCollisions;
    }

    public boolean getDebugActive() {
        return this.debugActive;
    }

    public boolean getDoubleTapGesturesEnabled() {
        return this.doubleTapGesturesEnabled;
    }

    public int getForegroundLoadColor() {
        return this.foregroundLoadColor;
    }

    public String getLocalIdeographFontFamily() {
        return this.localIdeographFontFamily;
    }

    public boolean getLogoEnabled() {
        return this.logoEnabled;
    }

    public int getLogoGravity() {
        return this.logoGravity;
    }

    public int[] getLogoMargins() {
        return this.logoMargins;
    }

    public double getMaxZoomPreference() {
        return this.maxZoom;
    }

    public double getMinZoomPreference() {
        return this.minZoom;
    }

    public float getPixelRatio() {
        return this.pixelRatio;
    }

    public boolean getPrefetchesTiles() {
        return this.prefetchesTiles;
    }

    public boolean getQuickZoomGesturesEnabled() {
        return this.quickZoomGesturesEnabled;
    }

    public boolean getRenderSurfaceOnTop() {
        return this.zMediaOverlay;
    }

    public boolean getRotateGesturesEnabled() {
        return this.rotateGesturesEnabled;
    }

    public boolean getScrollGesturesEnabled() {
        return this.scrollGesturesEnabled;
    }

    public boolean getTextureMode() {
        return this.textureMode;
    }

    public boolean getTiltGesturesEnabled() {
        return this.tiltGesturesEnabled;
    }

    public boolean getTranslucentTextureSurface() {
        return this.translucentTextureSurface;
    }

    public boolean getZoomGesturesEnabled() {
        return this.zoomGesturesEnabled;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((AnonymousClass002.A01(Double.doubleToLongBits(this.maxZoom), AnonymousClass002.A02(Double.doubleToLongBits(this.minZoom), ((((((((((((((((((((((((((AnonymousClass001.A03(this.cameraPosition) * 31) + (this.debugActive ? 1 : 0)) * 31) + (this.compassEnabled ? 1 : 0)) * 31) + (this.fadeCompassFacingNorth ? 1 : 0)) * 31) + this.compassGravity) * 31) + AnonymousClass001.A03(this.compassImage)) * 31) + Arrays.hashCode(this.compassMargins)) * 31) + (this.logoEnabled ? 1 : 0)) * 31) + this.logoGravity) * 31) + Arrays.hashCode(this.logoMargins)) * 31) + this.attributionTintColor) * 31) + (this.attributionEnabled ? 1 : 0)) * 31) + this.attributionGravity) * 31) + Arrays.hashCode(this.attributionMargins)) * 31) * 31) + (this.rotateGesturesEnabled ? 1 : 0)) * 31) + (this.scrollGesturesEnabled ? 1 : 0)) * 31) + (this.tiltGesturesEnabled ? 1 : 0)) * 31) + (this.zoomGesturesEnabled ? 1 : 0)) * 31) + (this.doubleTapGesturesEnabled ? 1 : 0)) * 31) + (this.quickZoomGesturesEnabled ? 1 : 0)) * 31) + C18P.A06(this.apiBaseUri)) * 31) + (this.textureMode ? 1 : 0)) * 31) + (this.translucentTextureSurface ? 1 : 0)) * 31) + (this.prefetchesTiles ? 1 : 0)) * 31) + (this.zMediaOverlay ? 1 : 0)) * 31) + AbstractC50863Ofy.A0E(this.localIdeographFontFamily)) * 31) + ((int) this.pixelRatio)) * 31) + (this.crossSourceCollisions ? 1 : 0);
    }

    public MapboxMapOptions localIdeographFontFamily(String str) {
        this.localIdeographFontFamily = str;
        return this;
    }

    public MapboxMapOptions logoEnabled(boolean z) {
        this.logoEnabled = z;
        return this;
    }

    public MapboxMapOptions logoGravity(int i) {
        this.logoGravity = i;
        return this;
    }

    public MapboxMapOptions logoMargins(int[] iArr) {
        this.logoMargins = iArr;
        return this;
    }

    public MapboxMapOptions maxZoomPreference(double d) {
        this.maxZoom = d;
        return this;
    }

    public MapboxMapOptions minZoomPreference(double d) {
        this.minZoom = d;
        return this;
    }

    public MapboxMapOptions pixelRatio(float f) {
        this.pixelRatio = f;
        return this;
    }

    public MapboxMapOptions quickZoomGesturesEnabled(boolean z) {
        this.quickZoomGesturesEnabled = z;
        return this;
    }

    public void renderSurfaceOnTop(boolean z) {
        this.zMediaOverlay = z;
    }

    public MapboxMapOptions rotateGesturesEnabled(boolean z) {
        this.rotateGesturesEnabled = z;
        return this;
    }

    public MapboxMapOptions scrollGesturesEnabled(boolean z) {
        this.scrollGesturesEnabled = z;
        return this;
    }

    public MapboxMapOptions setPrefetchesTiles(boolean z) {
        this.prefetchesTiles = z;
        return this;
    }

    public MapboxMapOptions textureMode(boolean z) {
        this.textureMode = z;
        return this;
    }

    public MapboxMapOptions tiltGesturesEnabled(boolean z) {
        this.tiltGesturesEnabled = z;
        return this;
    }

    public MapboxMapOptions translucentTextureSurface(boolean z) {
        this.translucentTextureSurface = z;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.cameraPosition, i);
        parcel.writeByte(this.debugActive ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.compassEnabled ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.compassGravity);
        parcel.writeIntArray(this.compassMargins);
        parcel.writeByte(this.fadeCompassFacingNorth ? (byte) 1 : (byte) 0);
        Drawable drawable = this.compassImage;
        parcel.writeParcelable(drawable != null ? BitmapUtils.getBitmapFromDrawable(drawable) : null, i);
        parcel.writeByte(this.logoEnabled ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.logoGravity);
        parcel.writeIntArray(this.logoMargins);
        parcel.writeByte(this.attributionEnabled ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.attributionGravity);
        parcel.writeIntArray(this.attributionMargins);
        parcel.writeInt(this.attributionTintColor);
        parcel.writeDouble(this.minZoom);
        parcel.writeDouble(this.maxZoom);
        parcel.writeByte(this.rotateGesturesEnabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.scrollGesturesEnabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.tiltGesturesEnabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.zoomGesturesEnabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.doubleTapGesturesEnabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.quickZoomGesturesEnabled ? (byte) 1 : (byte) 0);
        parcel.writeString(this.apiBaseUri);
        parcel.writeByte(this.textureMode ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.translucentTextureSurface ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.prefetchesTiles ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.zMediaOverlay ? (byte) 1 : (byte) 0);
        parcel.writeString(this.localIdeographFontFamily);
        parcel.writeFloat(this.pixelRatio);
        parcel.writeInt(this.foregroundLoadColor);
        parcel.writeByte(this.crossSourceCollisions ? (byte) 1 : (byte) 0);
    }

    public MapboxMapOptions zoomGesturesEnabled(boolean z) {
        this.zoomGesturesEnabled = z;
        return this;
    }

    /* renamed from: com.mapbox.mapboxsdk.maps.MapboxMapOptions$1 */
    public class C04761 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            MapboxMapOptions mapboxMapOptions = new MapboxMapOptions(parcel);
            synchronized (AnonymousClass085.A00) {
            }
            return mapboxMapOptions;
        }

        @Override // android.os.Parcelable.Creator
        public MapboxMapOptions[] newArray(int i) {
            return new MapboxMapOptions[i];
        }

        @Override // android.os.Parcelable.Creator
        public MapboxMapOptions createFromParcel(Parcel parcel) {
            return new MapboxMapOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object[] newArray(int i) {
            return new MapboxMapOptions[i];
        }
    }

    public /* synthetic */ MapboxMapOptions(Parcel parcel, C04761 c04761) {
        this(parcel);
    }

    @Deprecated
    public MapboxMapOptions() {
        AbstractC50867Og2.A12(this);
        this.zMediaOverlay = false;
        this.localIdeographFontFamily = "sans-serif";
        this.crossSourceCollisions = true;
    }
}
