package p000X;

import android.R;
import android.app.SearchableInfo;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.SearchView;
import com.facebook.resources.compat.RedexResourcesCompat;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hq9 */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC37415Hq9 extends AbstractC37416HqA implements View.OnClickListener {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public SearchableInfo A08;
    public Context A09;
    public ColorStateList A0A;
    public SearchView A0B;
    public WeakHashMap A0C;

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Drawable A00(ViewOnClickListenerC37415Hq9 viewOnClickListenerC37415Hq9, String str) throws Resources.NotFoundException, PackageManager.NameNotFoundException, NumberFormatException, IOException {
        int identifier;
        Drawable drawable;
        if (str != null && !str.isEmpty() && !ConstantsKt.CAMERA_ID_FRONT.equals(str)) {
            try {
                int i = Integer.parseInt(str);
                String strA00 = AbstractC93724aA.A00(294);
                Context context = viewOnClickListenerC37415Hq9.A09;
                String strA0H = AbstractC10760Rg.A0H(i, strA00, context.getPackageName(), "/");
                Drawable.ConstantState constantState = (Drawable.ConstantState) viewOnClickListenerC37415Hq9.A0C.get(strA0H);
                Drawable drawableNewDrawable = constantState == null ? null : constantState.newDrawable();
                if (drawableNewDrawable != null) {
                    return drawableNewDrawable;
                }
                Drawable drawable2 = context.getDrawable(i);
                if (drawable2 != null) {
                    viewOnClickListenerC37415Hq9.A0C.put(strA0H, drawable2.getConstantState());
                }
                return drawable2;
            } catch (Resources.NotFoundException unused) {
                Log.w("SuggestionsAdapter", AbstractC10760Rg.A0Z("Icon resource not found: ", str));
                return null;
            } catch (NumberFormatException unused2) {
                Drawable.ConstantState constantState2 = (Drawable.ConstantState) viewOnClickListenerC37415Hq9.A0C.get(str);
                drawableNewDrawable = constantState2 != null ? constantState2.newDrawable() : null;
                if (drawableNewDrawable == null) {
                    Uri uri = Uri.parse(str);
                    drawableNewDrawable = null;
                    try {
                        if (C18M.A00(157).equals(uri.getScheme())) {
                            try {
                                String authority = uri.getAuthority();
                                if (TextUtils.isEmpty(authority)) {
                                    throw new FileNotFoundException(AnonymousClass001.A0Z(uri, "No authority: ", AnonymousClass001.A0k()));
                                }
                                try {
                                    Resources resourcesForApplication = viewOnClickListenerC37415Hq9.A09.getPackageManager().getResourcesForApplication(authority);
                                    List<String> pathSegments = uri.getPathSegments();
                                    if (pathSegments == null) {
                                        throw new FileNotFoundException(AnonymousClass001.A0Z(uri, "No path: ", AnonymousClass001.A0k()));
                                    }
                                    int size = pathSegments.size();
                                    if (size == 1) {
                                        try {
                                            identifier = Integer.parseInt(C18N.A0w(pathSegments, 0));
                                        } catch (NumberFormatException unused3) {
                                            throw new FileNotFoundException(AnonymousClass001.A0Z(uri, "Single path segment is not a resource ID: ", AnonymousClass001.A0k()));
                                        }
                                    } else {
                                        if (size != 2) {
                                            throw new FileNotFoundException(AnonymousClass001.A0Z(uri, "More than two path segments: ", AnonymousClass001.A0k()));
                                        }
                                        identifier = RedexResourcesCompat.getIdentifier(resourcesForApplication, C18N.A0w(pathSegments, 1), C18N.A0w(pathSegments, 0), authority);
                                    }
                                    if (identifier == 0) {
                                        throw new FileNotFoundException(AnonymousClass001.A0Z(uri, "No resource found for: ", AnonymousClass001.A0k()));
                                    }
                                    drawable = resourcesForApplication.getDrawable(identifier);
                                } catch (PackageManager.NameNotFoundException unused4) {
                                    throw new FileNotFoundException(AnonymousClass001.A0Z(uri, "No package found for authority: ", AnonymousClass001.A0k()));
                                }
                            } catch (Resources.NotFoundException unused5) {
                                throw new FileNotFoundException(AnonymousClass001.A0Z(uri, "Resource does not exist: ", AnonymousClass001.A0k()));
                            }
                        } else {
                            InputStream inputStreamOpenInputStream = viewOnClickListenerC37415Hq9.A09.getContentResolver().openInputStream(uri);
                            if (inputStreamOpenInputStream == null) {
                                throw new FileNotFoundException(AnonymousClass001.A0Z(uri, "Failed to open ", AnonymousClass001.A0k()));
                            }
                            try {
                                drawable = Drawable.createFromStream(inputStreamOpenInputStream, null);
                                try {
                                    inputStreamOpenInputStream.close();
                                } catch (IOException e) {
                                    Log.e("SuggestionsAdapter", AnonymousClass001.A0Z(uri, "Error closing icon stream for ", AnonymousClass001.A0k()), e);
                                }
                            } catch (Throwable th) {
                                try {
                                    inputStreamOpenInputStream.close();
                                } catch (IOException e2) {
                                    Log.e("SuggestionsAdapter", AnonymousClass001.A0Z(uri, "Error closing icon stream for ", AnonymousClass001.A0k()), e2);
                                }
                                throw th;
                            }
                        }
                        drawableNewDrawable = drawable;
                    } catch (FileNotFoundException e3) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Icon not found: ");
                        sbA0k.append(uri);
                        AbstractC36438HSt.A1W(", ", sbA0k, e3);
                        Log.w("SuggestionsAdapter", sbA0k.toString());
                        if (drawableNewDrawable != null) {
                            viewOnClickListenerC37415Hq9.A0C.put(str, drawableNewDrawable.getConstantState());
                        }
                        return drawableNewDrawable;
                    }
                    if (drawableNewDrawable != null) {
                    }
                }
            }
        }
        return drawableNewDrawable;
    }

    public static String A01(Cursor cursor, int i) {
        String string = null;
        if (i == -1) {
            return null;
        }
        try {
            string = cursor.getString(i);
            return string;
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e);
            return string;
        }
    }

    @Override // p000X.AbstractC37283HmO
    public View A03(ViewGroup viewGroup) {
        View viewA0C = ECF.A0C(((AbstractC37416HqA) this).A02, viewGroup, ((AbstractC37416HqA) this).A01);
        J5S j5s = new J5S();
        j5s.A03 = ECF.A0D(viewA0C, R.id.text1);
        j5s.A04 = ECF.A0D(viewA0C, R.id.text2);
        j5s.A00 = AbstractC36435HSq.A0k(viewA0C, R.id.icon1);
        j5s.A01 = AbstractC36435HSq.A0k(viewA0C, R.id.icon2);
        j5s.A02 = AbstractC36435HSq.A0k(viewA0C, com.facebook.orca.R.id._name_removed__res_0x7f0b0743);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        viewA0C.setTag(j5s);
        AbstractC36435HSq.A0k(viewA0C, com.facebook.orca.R.id._name_removed__res_0x7f0b0743).setImageResource(this.A00);
        return viewA0C;
    }

    @Override // p000X.AbstractC37283HmO, p000X.InterfaceC44412KwG
    public void AEU(Cursor cursor) {
        try {
            super.AEU(cursor);
            if (cursor != null) {
                this.A05 = cursor.getColumnIndex("suggest_text_1");
                this.A06 = cursor.getColumnIndex("suggest_text_2");
                this.A07 = cursor.getColumnIndex("suggest_text_2_url");
                this.A02 = cursor.getColumnIndex("suggest_icon_1");
                this.A03 = cursor.getColumnIndex("suggest_icon_2");
                this.A01 = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e);
        }
    }

    @Override // p000X.AbstractC37283HmO, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View viewA0C = ECF.A0C(((AbstractC37416HqA) this).A02, viewGroup, ((AbstractC37416HqA) this).A00);
            if (viewA0C != null) {
                ((J5S) viewA0C.getTag()).A03.setText(e.toString());
            }
            return viewA0C;
        }
    }

    @Override // p000X.AbstractC37283HmO, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View viewA03 = A03(viewGroup);
            ((J5S) viewA03.getTag()).A03.setText(e.toString());
            return viewA03;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        Bundle extras;
        super.notifyDataSetChanged();
        Cursor cursor = ((AbstractC37283HmO) this).A02;
        if (cursor == null || (extras = cursor.getExtras()) == null) {
            return;
        }
        extras.getBoolean(ECE.A00(28));
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        Bundle extras;
        super.notifyDataSetInvalidated();
        Cursor cursor = ((AbstractC37283HmO) this).A02;
        if (cursor == null || (extras = cursor.getExtras()) == null) {
            return;
        }
        extras.getBoolean(ECE.A00(28));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(1438073736);
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.A0B.onQueryRefine((CharSequence) tag);
        }
        C0DX.A0B(553628035, iA05);
    }
}
