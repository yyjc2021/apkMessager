package com.mapbox.mapboxsdk.maps;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.util.Pair;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.mapbox.mapboxsdk.style.layers.Layer;
import com.mapbox.mapboxsdk.style.layers.TransitionOptions;
import com.mapbox.mapboxsdk.style.light.Light;
import com.mapbox.mapboxsdk.style.sources.Source;
import com.mapbox.mapboxsdk.utils.BitmapUtils;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC50865Og0;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class Style {
    public static final String DARK = "mapbox://styles/mapbox/dark-v10";
    public static final String LIGHT = "mapbox://styles/mapbox/light-v10";
    public static final String MAPBOX_STREETS = "mapbox://styles/mapbox/streets-v11";
    public static final String OUTDOORS = "mapbox://styles/mapbox/outdoors-v11";
    public static final String SATELLITE = "mapbox://styles/mapbox/satellite-v9";
    public static final String SATELLITE_STREETS = "mapbox://styles/mapbox/satellite-streets-v11";
    public static final String TRAFFIC_DAY = "mapbox://styles/mapbox/traffic-day-v2";
    public static final String TRAFFIC_NIGHT = "mapbox://styles/mapbox/traffic-night-v2";
    public final Builder builder;
    public boolean fullyLoaded;
    public final HashMap images;
    public final HashMap layers;
    public final NativeMap nativeMap;
    public final HashMap sources;

    public class BitmapImageConversionTask extends AsyncTask {
        public WeakReference nativeMap;

        public BitmapImageConversionTask(NativeMap nativeMap) {
            this.nativeMap = AbstractC93734aB.A1C(nativeMap);
        }

        @Override // android.os.AsyncTask
        public Image[] doInBackground(Builder.ImageWrapper... imageWrapperArr) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Builder.ImageWrapper imageWrapper : imageWrapperArr) {
                arrayListA0t.add(Style.toImage(imageWrapper));
            }
            return (Image[]) arrayListA0t.toArray(new Image[arrayListA0t.size()]);
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Image[] imageArr) {
            super.onPostExecute((BitmapImageConversionTask) imageArr);
            NativeMap nativeMap = (NativeMap) this.nativeMap.get();
            if (nativeMap == null || nativeMap.isDestroyed()) {
                return;
            }
            nativeMap.addImages(imageArr);
        }
    }

    public interface OnStyleLoaded {
        void onStyleLoaded(Style style);
    }

    public Style(Builder builder, NativeMap nativeMap) {
        this.sources = AnonymousClass001.A0w();
        this.layers = AnonymousClass001.A0w();
        this.images = AnonymousClass001.A0w();
        this.builder = builder;
        this.nativeMap = nativeMap;
    }

    public static Image toImage(Builder.ImageWrapper imageWrapper) {
        Bitmap bitmapCopy = imageWrapper.bitmap;
        Bitmap.Config config = bitmapCopy.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config != config2) {
            bitmapCopy = bitmapCopy.copy(config2, false);
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapCopy.getByteCount());
        bitmapCopy.copyPixelsToBuffer(byteBufferAllocate);
        return new Image(byteBufferAllocate.array(), bitmapCopy.getDensity() / 160.0f, imageWrapper.f3850id, bitmapCopy.getWidth(), bitmapCopy.getHeight(), imageWrapper.sdf);
    }

    private void validateState(String str) {
        if (!this.fullyLoaded) {
            throw AnonymousClass001.A0P(String.format("Calling %s when a newer style is loading/has loaded.", str));
        }
    }

    public void addImage(String str, Drawable drawable) {
        Bitmap bitmapFromDrawable = BitmapUtils.getBitmapFromDrawable(drawable);
        if (bitmapFromDrawable == null) {
            throw AnonymousClass001.A0L("Provided drawable couldn't be converted to a Bitmap.");
        }
        addImage(str, bitmapFromDrawable, false);
    }

    public void addImageAsync(String str, Drawable drawable) {
        Bitmap bitmapFromDrawable = BitmapUtils.getBitmapFromDrawable(drawable);
        if (bitmapFromDrawable == null) {
            throw AnonymousClass001.A0L("Provided drawable couldn't be converted to a Bitmap.");
        }
        addImageAsync(str, bitmapFromDrawable, false);
    }

    public void addImages(HashMap map) {
        addImages(map, false);
    }

    public void addImagesAsync(HashMap map) {
        addImagesAsync(map, false);
    }

    public void addLayer(Layer layer) {
        validateState("addLayer");
        this.nativeMap.addLayer(layer);
        HashMap map = this.layers;
        AbstractC50865Og0.A1D();
        map.put(layer.nativeGetId(), layer);
    }

    public void addLayerAbove(Layer layer, String str) {
        validateState("addLayerAbove");
        this.nativeMap.addLayerAbove(layer, str);
        HashMap map = this.layers;
        AbstractC50865Og0.A1D();
        map.put(layer.nativeGetId(), layer);
    }

    public void addLayerAt(Layer layer, int i) {
        validateState("addLayerAbove");
        this.nativeMap.addLayerAt(layer, i);
        HashMap map = this.layers;
        AbstractC50865Og0.A1D();
        map.put(layer.nativeGetId(), layer);
    }

    public void addLayerBelow(Layer layer, String str) {
        validateState("addLayerBelow");
        this.nativeMap.addLayerBelow(layer, str);
        HashMap map = this.layers;
        AbstractC50865Og0.A1D();
        map.put(layer.nativeGetId(), layer);
    }

    public void addSource(Source source) {
        validateState("addSource");
        this.nativeMap.addSource(source);
        HashMap map = this.sources;
        AbstractC50865Og0.A1E();
        map.put(source.nativeGetId(), source);
    }

    public void clear() {
        this.fullyLoaded = false;
        Iterator itA11 = AnonymousClass001.A11(this.sources);
        while (itA11.hasNext()) {
            Source source = (Source) itA11.next();
            if (source != null) {
                source.detached = true;
                this.nativeMap.removeSource(source);
            }
        }
        Iterator itA112 = AnonymousClass001.A11(this.layers);
        while (itA112.hasNext()) {
            Layer layer = (Layer) itA112.next();
            if (layer != null) {
                layer.detached = true;
                this.nativeMap.removeLayer(layer);
            }
        }
        Iterator itA10 = AnonymousClass001.A10(this.images);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            this.nativeMap.removeImage(AnonymousClass001.A0j(entryA13));
            ((Bitmap) entryA13.getValue()).recycle();
        }
        this.sources.clear();
        this.layers.clear();
        this.images.clear();
    }

    public Bitmap getImage(String str) {
        validateState("getImage");
        return this.nativeMap.getImage(str);
    }

    public String getJson() {
        validateState("getJson");
        return this.nativeMap.getStyleJson();
    }

    public Layer getLayer(String str) {
        validateState("getLayer");
        Layer layer = (Layer) this.layers.get(str);
        return layer == null ? this.nativeMap.getLayer(str) : layer;
    }

    public Layer getLayerAs(String str) {
        validateState("getLayerAs");
        return this.nativeMap.getLayer(str);
    }

    public List getLayers() {
        validateState("getLayers");
        return this.nativeMap.getLayers();
    }

    public Light getLight() {
        validateState("getLight");
        return this.nativeMap.getLight();
    }

    public Source getSource(String str) {
        validateState("getSource");
        Source source = (Source) this.sources.get(str);
        return source == null ? this.nativeMap.getSource(str) : source;
    }

    public Source getSourceAs(String str) {
        validateState("getSourceAs");
        return this.sources.containsKey(str) ? (Source) this.sources.get(str) : this.nativeMap.getSource(str);
    }

    public List getSources() {
        validateState("getSources");
        return this.nativeMap.getSources();
    }

    public TransitionOptions getTransition() {
        validateState("getTransition");
        return this.nativeMap.getTransitionOptions();
    }

    public String getUri() {
        validateState("getUri");
        return this.nativeMap.getStyleUri();
    }

    @Deprecated
    public String getUrl() {
        validateState("getUrl");
        return this.nativeMap.getStyleUri();
    }

    public boolean isFullyLoaded() {
        return this.fullyLoaded;
    }

    public void onDidFinishLoadingStyle() {
        if (this.fullyLoaded) {
            return;
        }
        this.fullyLoaded = true;
        Iterator it = this.builder.sources.iterator();
        while (it.hasNext()) {
            addSource((Source) it.next());
        }
        for (Builder.LayerWrapper layerWrapper : this.builder.layers) {
            if (layerWrapper instanceof Builder.LayerAtWrapper) {
                addLayerAt(layerWrapper.layer, ((Builder.LayerAtWrapper) layerWrapper).index);
            } else if (layerWrapper instanceof Builder.LayerAboveWrapper) {
                addLayerAbove(layerWrapper.layer, ((Builder.LayerAboveWrapper) layerWrapper).aboveLayer);
            } else {
                addLayerBelow(layerWrapper.layer, layerWrapper instanceof Builder.LayerBelowWrapper ? ((Builder.LayerBelowWrapper) layerWrapper).belowLayer : MapboxConstants.LAYER_ID_ANNOTATIONS);
            }
        }
        for (Builder.ImageWrapper imageWrapper : this.builder.images) {
            addImage(imageWrapper.f3850id, imageWrapper.bitmap, imageWrapper.sdf);
        }
        TransitionOptions transitionOptions = this.builder.transitionOptions;
        if (transitionOptions != null) {
            setTransition(transitionOptions);
        }
    }

    public void removeImage(String str) {
        validateState("removeImage");
        this.nativeMap.removeImage(str);
    }

    public boolean removeLayer(Layer layer) {
        validateState("removeLayer");
        HashMap map = this.layers;
        AbstractC50865Og0.A1D();
        map.remove(layer.nativeGetId());
        return this.nativeMap.removeLayer(layer);
    }

    public boolean removeLayerAt(int i) {
        validateState("removeLayerAt");
        return this.nativeMap.removeLayerAt(i);
    }

    public boolean removeSource(Source source) {
        validateState("removeSource");
        HashMap map = this.sources;
        AbstractC50865Og0.A1E();
        map.remove(source.nativeGetId());
        return this.nativeMap.removeSource(source);
    }

    public void setTransition(TransitionOptions transitionOptions) {
        validateState("setTransition");
        this.nativeMap.setTransitionOptions(transitionOptions);
    }

    public final class Builder {
        public String styleJson;
        public String styleUri;
        public TransitionOptions transitionOptions;
        public final List sources = AnonymousClass001.A0t();
        public final List layers = AnonymousClass001.A0t();
        public final List images = AnonymousClass001.A0t();

        public class ImageWrapper {
            public Bitmap bitmap;

            /* renamed from: id */
            public String f3850id;
            public boolean sdf;

            public ImageWrapper(String str, Bitmap bitmap, boolean z) {
                this.f3850id = str;
                this.bitmap = bitmap;
                this.sdf = z;
            }

            public static ImageWrapper[] convertToImageArray(HashMap map, boolean z) {
                ImageWrapper[] imageWrapperArr = new ImageWrapper[map.size()];
                ArrayList arrayListA0v = AnonymousClass001.A0v(map.keySet());
                for (int i = 0; i < map.size(); i++) {
                    String str = (String) arrayListA0v.get(i);
                    imageWrapperArr[i] = new ImageWrapper(str, (Bitmap) map.get(str), z);
                }
                return imageWrapperArr;
            }
        }

        public class LayerAboveWrapper extends LayerWrapper {
            public String aboveLayer;

            public LayerAboveWrapper(Layer layer, String str) {
                super(layer);
                this.aboveLayer = str;
            }
        }

        public class LayerAtWrapper extends LayerWrapper {
            public int index;

            public LayerAtWrapper(Layer layer, int i) {
                super(layer);
                this.index = i;
            }
        }

        public class LayerBelowWrapper extends LayerWrapper {
            public String belowLayer;

            public LayerBelowWrapper(Layer layer, String str) {
                super(layer);
                this.belowLayer = str;
            }
        }

        public class LayerWrapper {
            public Layer layer;

            public LayerWrapper(Layer layer) {
                this.layer = layer;
            }
        }

        public Style build(NativeMap nativeMap) {
            return new Style(this, nativeMap);
        }

        public Builder fromJson(String str) {
            this.styleJson = str;
            return this;
        }

        public Builder fromUri(String str) {
            this.styleUri = str;
            return this;
        }

        @Deprecated
        public Builder fromUrl(String str) {
            this.styleUri = str;
            return this;
        }

        public List getImages() {
            return this.images;
        }

        public String getJson() {
            return this.styleJson;
        }

        public List getLayers() {
            return this.layers;
        }

        public List getSources() {
            return this.sources;
        }

        public TransitionOptions getTransitionOptions() {
            return this.transitionOptions;
        }

        public String getUri() {
            return this.styleUri;
        }

        public Builder withBitmapImages(Pair... pairArr) {
            for (Pair pair : pairArr) {
                withImage((String) pair.first, (Bitmap) pair.second, false);
            }
            return this;
        }

        public Builder withDrawableImages(Pair... pairArr) {
            withDrawableImages(false, pairArr);
            return this;
        }

        public Builder withImage(String str, Drawable drawable) {
            Bitmap bitmapFromDrawable = BitmapUtils.getBitmapFromDrawable(drawable);
            if (bitmapFromDrawable == null) {
                throw AnonymousClass001.A0L("Provided drawable couldn't be converted to a Bitmap.");
            }
            withImage(str, bitmapFromDrawable, false);
            return this;
        }

        public Builder withLayer(Layer layer) {
            this.layers.add(new LayerWrapper(layer));
            return this;
        }

        public Builder withLayerAbove(Layer layer, String str) {
            this.layers.add(new LayerAboveWrapper(layer, str));
            return this;
        }

        public Builder withLayerAt(Layer layer, int i) {
            this.layers.add(new LayerAtWrapper(layer, i));
            return this;
        }

        public Builder withLayerBelow(Layer layer, String str) {
            this.layers.add(new LayerBelowWrapper(layer, str));
            return this;
        }

        public Builder withLayers(Layer... layerArr) {
            for (Layer layer : layerArr) {
                this.layers.add(new LayerWrapper(layer));
            }
            return this;
        }

        public Builder withSource(Source source) {
            this.sources.add(source);
            return this;
        }

        public Builder withSources(Source... sourceArr) {
            this.sources.addAll(Arrays.asList(sourceArr));
            return this;
        }

        public Builder withTransition(TransitionOptions transitionOptions) {
            this.transitionOptions = transitionOptions;
            return this;
        }

        public Builder withBitmapImages(boolean z, Pair... pairArr) {
            for (Pair pair : pairArr) {
                withImage((String) pair.first, (Bitmap) pair.second, z);
            }
            return this;
        }

        public Builder withDrawableImages(boolean z, Pair... pairArr) {
            for (Pair pair : pairArr) {
                Bitmap bitmapFromDrawable = BitmapUtils.getBitmapFromDrawable((Drawable) pair.second);
                if (bitmapFromDrawable != null) {
                    withImage((String) pair.first, bitmapFromDrawable, z);
                } else {
                    throw AnonymousClass001.A0L("Provided drawable couldn't be converted to a Bitmap.");
                }
            }
            return this;
        }

        public Builder withImage(String str, Drawable drawable, boolean z) {
            Bitmap bitmapFromDrawable = BitmapUtils.getBitmapFromDrawable(drawable);
            if (bitmapFromDrawable != null) {
                withImage(str, bitmapFromDrawable, z);
                return this;
            }
            throw AnonymousClass001.A0L("Provided drawable couldn't be converted to a Bitmap.");
        }

        public Builder withImage(String str, Bitmap bitmap) {
            withImage(str, bitmap, false);
            return this;
        }

        public Builder withImage(String str, Bitmap bitmap, boolean z) {
            this.images.add(new ImageWrapper(str, bitmap, z));
            return this;
        }
    }

    public void addImage(String str, Bitmap bitmap, boolean z) {
        validateState("addImage");
        this.nativeMap.addImages(new Image[]{toImage(new Builder.ImageWrapper(str, bitmap, z))});
    }

    public void addImageAsync(String str, Bitmap bitmap, boolean z) {
        validateState("addImage");
        new BitmapImageConversionTask(this.nativeMap).execute(new Builder.ImageWrapper(str, bitmap, z));
    }

    public void addImages(HashMap map, boolean z) {
        validateState("addImage");
        Image[] imageArr = new Image[map.size()];
        int i = 0;
        for (Builder.ImageWrapper imageWrapper : Builder.ImageWrapper.convertToImageArray(map, z)) {
            imageArr[i] = toImage(imageWrapper);
            i++;
        }
        this.nativeMap.addImages(imageArr);
    }

    public void addImagesAsync(HashMap map, boolean z) {
        validateState("addImages");
        new BitmapImageConversionTask(this.nativeMap).execute(Builder.ImageWrapper.convertToImageArray(map, z));
    }

    public boolean removeLayer(String str) {
        validateState("removeLayer");
        this.layers.remove(str);
        return this.nativeMap.removeLayer(str);
    }

    public boolean removeSource(String str) {
        validateState("removeSource");
        this.sources.remove(str);
        return this.nativeMap.removeSource(str);
    }

    public void addImage(String str, Bitmap bitmap) {
        addImage(str, bitmap, false);
    }

    public void addImageAsync(String str, Bitmap bitmap) {
        addImageAsync(str, bitmap, false);
    }
}
