package com.mapbox.mapboxsdk.maps;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.MapStrictMode;
import com.mapbox.mapboxsdk.Mapbox;
import com.mapbox.mapboxsdk.attribution.Attribution;
import com.mapbox.mapboxsdk.attribution.AttributionParser;
import com.mapbox.mapboxsdk.camera.CameraPosition;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.style.sources.Source;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import p000X.AbstractC50865Og0;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C18O;

/* loaded from: classes10.dex */
public class AttributionDialogManager implements View.OnClickListener, DialogInterface.OnClickListener {
    public static final String MAP_FEEDBACK_LOCATION_FORMAT = "https://apps.mapbox.com/feedback/#/%f/%f/%d";
    public static final String MAP_FEEDBACK_URL = "https://apps.mapbox.com/feedback";
    public Set attributionSet;
    public final Context context;
    public AlertDialog dialog;
    public final MapboxMap mapboxMap;

    /* renamed from: com.mapbox.mapboxsdk.maps.AttributionDialogManager$1 */
    public class DialogInterfaceOnClickListenerC04621 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC04621() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            TelemetryDefinition telemetryDefinition = Mapbox.INSTANCE.telemetry;
            if (telemetryDefinition != null) {
                telemetryDefinition.setUserTelemetryRequestState(true);
            }
            dialogInterface.cancel();
        }
    }

    /* renamed from: com.mapbox.mapboxsdk.maps.AttributionDialogManager$2 */
    public class DialogInterfaceOnClickListenerC04632 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC04632() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            AttributionDialogManager attributionDialogManager = AttributionDialogManager.this;
            attributionDialogManager.showWebPage(attributionDialogManager.context.getResources().getString(C0424R.string.mapbox_telemetryLink));
            dialogInterface.cancel();
        }
    }

    /* renamed from: com.mapbox.mapboxsdk.maps.AttributionDialogManager$3 */
    public class DialogInterfaceOnClickListenerC04643 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC04643() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            TelemetryDefinition telemetryDefinition = Mapbox.INSTANCE.telemetry;
            if (telemetryDefinition != null) {
                telemetryDefinition.setUserTelemetryRequestState(false);
            }
            dialogInterface.cancel();
        }
    }

    public class AttributionBuilder {
        public final WeakReference context;
        public final MapboxMap mapboxMap;

        public AttributionBuilder(MapboxMap mapboxMap, Context context) {
            this.mapboxMap = mapboxMap;
            this.context = AbstractC93734aB.A1C(context);
        }

        public Set build() {
            Context context = (Context) this.context.get();
            if (context == null) {
                return Collections.emptySet();
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Style style = this.mapboxMap.getStyle();
            if (style != null) {
                for (Source source : style.getSources()) {
                    AbstractC50865Og0.A1E();
                    if (!source.nativeGetAttribution().isEmpty()) {
                        AbstractC50865Og0.A1E();
                        arrayListA0t.add(source.nativeGetAttribution());
                    }
                }
            }
            return new AttributionParser.Options(context).withCopyrightSign(true).withImproveMap(true).withTelemetryAttribution(true).withAttributionData(AnonymousClass001.A1b(arrayListA0t)).build().getAttributions();
        }
    }

    public AttributionDialogManager(Context context, MapboxMap mapboxMap) {
        this.context = context;
        this.mapboxMap = mapboxMap;
    }

    private String buildMapFeedbackMapUrl(CameraPosition cameraPosition) {
        if (cameraPosition == null) {
            return MAP_FEEDBACK_URL;
        }
        Locale locale = Locale.getDefault();
        LatLng latLng = cameraPosition.target;
        return String.format(locale, MAP_FEEDBACK_LOCATION_FORMAT, C18O.A1a(Double.valueOf(latLng.longitude), Double.valueOf(latLng.latitude), (int) cameraPosition.zoom));
    }

    private String[] getAttributionTitles() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = this.attributionSet.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(((Attribution) it.next()).getTitle());
        }
        return AnonymousClass001.A1b(arrayListA0t);
    }

    private boolean isLatestEntry(int i) {
        return i == getAttributionTitles().length - 1;
    }

    private void showMapFeedbackWebPage(int i) {
        Set set = this.attributionSet;
        String url = ((Attribution[]) set.toArray(new Attribution[set.size()]))[i].getUrl();
        if (url.contains(MAP_FEEDBACK_URL)) {
            url = buildMapFeedbackMapUrl(AbstractC50865Og0.A0Y(this.mapboxMap));
        }
        showWebPage(url);
    }

    private void showTelemetryDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.context);
        builder.setTitle(C0424R.string.mapbox_attributionTelemetryTitle);
        builder.setMessage(C0424R.string.mapbox_attributionTelemetryMessage);
        builder.setPositiveButton(C0424R.string.mapbox_attributionTelemetryPositive, new DialogInterface.OnClickListener() { // from class: com.mapbox.mapboxsdk.maps.AttributionDialogManager.1
            public DialogInterfaceOnClickListenerC04621() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                TelemetryDefinition telemetryDefinition = Mapbox.INSTANCE.telemetry;
                if (telemetryDefinition != null) {
                    telemetryDefinition.setUserTelemetryRequestState(true);
                }
                dialogInterface.cancel();
            }
        });
        builder.setNeutralButton(C0424R.string.mapbox_attributionTelemetryNeutral, new DialogInterface.OnClickListener() { // from class: com.mapbox.mapboxsdk.maps.AttributionDialogManager.2
            public DialogInterfaceOnClickListenerC04632() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                AttributionDialogManager attributionDialogManager = AttributionDialogManager.this;
                attributionDialogManager.showWebPage(attributionDialogManager.context.getResources().getString(C0424R.string.mapbox_telemetryLink));
                dialogInterface.cancel();
            }
        });
        builder.setNegativeButton(C0424R.string.mapbox_attributionTelemetryNegative, new DialogInterface.OnClickListener() { // from class: com.mapbox.mapboxsdk.maps.AttributionDialogManager.3
            public DialogInterfaceOnClickListenerC04643() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                TelemetryDefinition telemetryDefinition = Mapbox.INSTANCE.telemetry;
                if (telemetryDefinition != null) {
                    telemetryDefinition.setUserTelemetryRequestState(false);
                }
                dialogInterface.cancel();
            }
        });
        builder.show();
    }

    public void showWebPage(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            this.context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this.context, C0424R.string.mapbox_attributionErrorNoBrowser, 1).show();
            MapStrictMode.strictModeViolation(e);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(-1444342116);
        this.attributionSet = new AttributionBuilder(this.mapboxMap, view.getContext()).build();
        Context context = this.context;
        if (!(context instanceof Activity) || !((Activity) context).isFinishing()) {
            showAttributionDialog(getAttributionTitles());
        }
        C0DX.A0B(-965640579, iA05);
    }

    public void onStop() {
        AlertDialog alertDialog = this.dialog;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.dialog.dismiss();
    }

    public void showAttributionDialog(String[] strArr) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.context);
        builder.setTitle(C0424R.string.mapbox_attributionsDialogTitle);
        builder.setAdapter(new ArrayAdapter(this.context, 2132673475, strArr), this);
        this.dialog = builder.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (isLatestEntry(i)) {
            showTelemetryDialog();
        } else {
            showMapFeedbackWebPage(i);
        }
    }
}
