package p000X;

import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.orca.R;
import java.io.IOException;
import java.util.WeakHashMap;

/* renamed from: X.HmO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC37283HmO extends BaseAdapter implements InterfaceC44412KwG, Filterable {
    public int A00;
    public Context A01;
    public Cursor A02;
    public DataSetObserver A03;
    public C37036HhV A04;
    public boolean A05;
    public boolean A06;
    public C37293Hmf A07;

    /* JADX WARN: Multi-variable type inference failed */
    private void A02(Cursor cursor, View view) throws Resources.NotFoundException, PackageManager.NameNotFoundException, NumberFormatException, IOException {
        Drawable drawableA00;
        ActivityInfo activityInfo;
        int iconResource;
        String strA01;
        ViewOnClickListenerC37415Hq9 viewOnClickListenerC37415Hq9 = (ViewOnClickListenerC37415Hq9) this;
        J5S j5s = (J5S) view.getTag();
        int i = viewOnClickListenerC37415Hq9.A01;
        int i2 = i != -1 ? cursor.getInt(i) : 0;
        TextView textView = j5s.A03;
        if (textView != null) {
            String strA012 = ViewOnClickListenerC37415Hq9.A01(cursor, viewOnClickListenerC37415Hq9.A05);
            textView.setText(strA012);
            textView.setVisibility(AbstractC36437HSs.A04(TextUtils.isEmpty(strA012) ? 1 : 0));
        }
        TextView textView2 = j5s.A04;
        if (textView2 != null) {
            String strA013 = ViewOnClickListenerC37415Hq9.A01(cursor, viewOnClickListenerC37415Hq9.A07);
            if (strA013 != null) {
                if (viewOnClickListenerC37415Hq9.A0A == null) {
                    TypedValue typedValueA0g = AbstractC36435HSq.A0g();
                    Context context = viewOnClickListenerC37415Hq9.A09;
                    context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040d4c, typedValueA0g, true);
                    viewOnClickListenerC37415Hq9.A0A = context.getResources().getColorStateList(typedValueA0g.resourceId);
                }
                SpannableString spannableStringA0d = AbstractC36435HSq.A0d(strA013);
                spannableStringA0d.setSpan(new TextAppearanceSpan(null, 0, 0, viewOnClickListenerC37415Hq9.A0A, null), 0, strA013.length(), 33);
                strA01 = spannableStringA0d;
            } else {
                strA01 = ViewOnClickListenerC37415Hq9.A01(cursor, viewOnClickListenerC37415Hq9.A06);
            }
            if (TextUtils.isEmpty(strA01)) {
                if (textView != null) {
                    textView.setSingleLine(false);
                    textView.setMaxLines(2);
                }
            } else if (textView != null) {
                textView.setSingleLine(true);
                textView.setMaxLines(1);
            }
            textView2.setText(strA01);
            textView2.setVisibility(AbstractC36437HSs.A04(TextUtils.isEmpty(strA01) ? 1 : 0));
        }
        ImageView imageView = j5s.A00;
        if (imageView != null) {
            int i3 = viewOnClickListenerC37415Hq9.A02;
            if (i3 == -1) {
                drawableA00 = null;
            } else {
                drawableA00 = ViewOnClickListenerC37415Hq9.A00(viewOnClickListenerC37415Hq9, cursor.getString(i3));
                if (drawableA00 == null) {
                    ComponentName searchActivity = viewOnClickListenerC37415Hq9.A08.getSearchActivity();
                    String strFlattenToShortString = searchActivity.flattenToShortString();
                    WeakHashMap weakHashMap = viewOnClickListenerC37415Hq9.A0C;
                    Drawable.ConstantState constantState = null;
                    if (weakHashMap.containsKey(strFlattenToShortString)) {
                        Drawable.ConstantState constantState2 = (Drawable.ConstantState) weakHashMap.get(strFlattenToShortString);
                        if (constantState2 != null) {
                            drawableA00 = constantState2.newDrawable(viewOnClickListenerC37415Hq9.A09.getResources());
                        }
                        drawableA00 = viewOnClickListenerC37415Hq9.A09.getPackageManager().getDefaultActivityIcon();
                    } else {
                        PackageManager packageManager = viewOnClickListenerC37415Hq9.A09.getPackageManager();
                        try {
                            activityInfo = packageManager.getActivityInfo(searchActivity, 128);
                            iconResource = activityInfo.getIconResource();
                        } catch (PackageManager.NameNotFoundException e) {
                            Log.w("SuggestionsAdapter", e.toString());
                            drawableA00 = null;
                        }
                        if (iconResource == 0) {
                            drawableA00 = null;
                            weakHashMap.put(strFlattenToShortString, constantState);
                        } else {
                            drawableA00 = packageManager.getDrawable(searchActivity.getPackageName(), iconResource, ((ComponentInfo) activityInfo).applicationInfo);
                            if (drawableA00 == null) {
                                Log.w("SuggestionsAdapter", AbstractC10760Rg.A0F(iconResource, "Invalid icon resource ", " for ", searchActivity.flattenToShortString()));
                                drawableA00 = null;
                                weakHashMap.put(strFlattenToShortString, constantState);
                            } else {
                                constantState = drawableA00.getConstantState();
                                weakHashMap.put(strFlattenToShortString, constantState);
                            }
                        }
                    }
                    if (drawableA00 == null) {
                        drawableA00 = viewOnClickListenerC37415Hq9.A09.getPackageManager().getDefaultActivityIcon();
                    }
                }
            }
            imageView.setImageDrawable(drawableA00);
            if (drawableA00 == null) {
                imageView.setVisibility(4);
            } else {
                imageView.setVisibility(0);
                drawableA00.setVisible(false, false);
                drawableA00.setVisible(true, false);
            }
        }
        ImageView imageView2 = j5s.A01;
        if (imageView2 != null) {
            int i4 = viewOnClickListenerC37415Hq9.A03;
            Drawable drawableA002 = i4 == -1 ? null : ViewOnClickListenerC37415Hq9.A00(viewOnClickListenerC37415Hq9, cursor.getString(i4));
            imageView2.setImageDrawable(drawableA002);
            if (drawableA002 == null) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                drawableA002.setVisible(false, false);
                drawableA002.setVisible(true, false);
            }
        }
        int i5 = viewOnClickListenerC37415Hq9.A04;
        if (i5 != 2 && (i5 != 1 || (i2 & 1) == 0)) {
            j5s.A02.setVisibility(8);
            return;
        }
        ImageView imageView3 = j5s.A02;
        imageView3.setVisibility(0);
        imageView3.setTag(textView.getText());
        imageView3.setOnClickListener(viewOnClickListenerC37415Hq9);
    }

    public abstract View A03(ViewGroup viewGroup);

    @Override // p000X.InterfaceC44412KwG
    public void AEU(Cursor cursor) {
        Cursor cursor2 = this.A02;
        if (cursor != cursor2) {
            if (cursor2 != null) {
                C37036HhV c37036HhV = this.A04;
                if (c37036HhV != null) {
                    cursor2.unregisterContentObserver(c37036HhV);
                }
                DataSetObserver dataSetObserver = this.A03;
                if (dataSetObserver != null) {
                    cursor2.unregisterDataSetObserver(dataSetObserver);
                }
            }
            this.A02 = cursor;
            if (cursor != null) {
                C37036HhV c37036HhV2 = this.A04;
                if (c37036HhV2 != null) {
                    cursor.registerContentObserver(c37036HhV2);
                }
                DataSetObserver dataSetObserver2 = this.A03;
                if (dataSetObserver2 != null) {
                    cursor.registerDataSetObserver(dataSetObserver2);
                }
                this.A00 = cursor.getColumnIndexOrThrow("_id");
                this.A06 = true;
                AbstractC17590kg.A00(this, 561553197);
            } else {
                this.A00 = -1;
                this.A06 = false;
                AbstractC17590kg.A01(this, 1995949606);
            }
            if (cursor2 != null) {
                cursor2.close();
            }
        }
    }

    @Override // p000X.InterfaceC44412KwG
    public CharSequence AIW(Cursor cursor) {
        ViewOnClickListenerC37415Hq9 viewOnClickListenerC37415Hq9 = (ViewOnClickListenerC37415Hq9) this;
        if (cursor != null) {
            String strA01 = ViewOnClickListenerC37415Hq9.A01(cursor, cursor.getColumnIndex("suggest_intent_query"));
            if (strA01 == null) {
                SearchableInfo searchableInfo = viewOnClickListenerC37415Hq9.A08;
                if ((!searchableInfo.shouldRewriteQueryFromData() || (strA01 = ViewOnClickListenerC37415Hq9.A01(cursor, cursor.getColumnIndex("suggest_intent_data"))) == null) && (!searchableInfo.shouldRewriteQueryFromText() || (strA01 = ViewOnClickListenerC37415Hq9.A01(cursor, cursor.getColumnIndex("suggest_text_1"))) == null)) {
                }
            }
            return strA01;
        }
        return null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.A06 || (cursor = this.A02) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) throws Resources.NotFoundException, PackageManager.NameNotFoundException, NumberFormatException, IOException {
        if (!this.A06) {
            return null;
        }
        this.A02.moveToPosition(i);
        if (view == null) {
            AbstractC37416HqA abstractC37416HqA = (AbstractC37416HqA) this;
            view = ECF.A0C(abstractC37416HqA.A02, viewGroup, abstractC37416HqA.A00);
        }
        A02(this.A02, view);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        C37293Hmf c37293Hmf = this.A07;
        if (c37293Hmf != null) {
            return c37293Hmf;
        }
        C37293Hmf c37293Hmf2 = new C37293Hmf();
        c37293Hmf2.A00 = this;
        this.A07 = c37293Hmf2;
        return c37293Hmf2;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.A06 || (cursor = this.A02) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.A02;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (this.A06 && (cursor = this.A02) != null && cursor.moveToPosition(i)) {
            return this.A02.getLong(this.A00);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) throws Resources.NotFoundException, PackageManager.NameNotFoundException, NumberFormatException, IOException {
        if (!this.A06) {
            throw AnonymousClass001.A0P("this should only be called when the cursor is valid");
        }
        if (!this.A02.moveToPosition(i)) {
            throw C18O.A0V("couldn't move cursor to position ", i);
        }
        if (view == null) {
            view = A03(viewGroup);
        }
        A02(this.A02, view);
        return view;
    }
}
