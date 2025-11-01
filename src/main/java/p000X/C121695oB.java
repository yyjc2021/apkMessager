package p000X;

import android.R;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.5oB */
/* loaded from: classes4.dex */
public final class C121695oB implements CallerContextable {
    public static final CallerContext A06 = CallerContext.A08(C121695oB.class, "shortcut");
    public static final String __redex_internal_original_name = "InstallShortcutHelper";
    public InterfaceC76673fl A00;
    public final Context A01;
    public final Resources A02;
    public final C0M4 A03 = new C271818c(32785);
    public final C0M4 A05 = new C271818c(16398);
    public final C0M4 A04 = new C271818c(32821);

    public C121695oB(C45U c45u) {
        this.A00 = c45u.BBz();
        Context context = (Context) AbstractC272018e.A09(null, 66026);
        this.A01 = context;
        this.A02 = context.getResources();
    }

    public static Bitmap A00(Bitmap bitmap, C121695oB c121695oB, Integer num, int i) {
        if (bitmap == null && (bitmap = BitmapFactory.decodeResource(c121695oB.A02, C01892.no_shortcut_icon)) == null) {
            return null;
        }
        int iA02 = c121695oB.A02();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iA02, iA02, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawARGB(0, 0, 0, 0);
        Context context = c121695oB.A01;
        C41611rx c41611rx = C41601rw.A02;
        canvas.drawColor(c41611rx.A01(context));
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(c41611rx.A01(context));
        Rect rectA0G = AbstractC93754aD.A0G(bitmap, 0);
        float f = i;
        float fMax = Math.max(f / bitmap.getWidth(), f / bitmap.getHeight());
        int iRound = Math.round(bitmap.getWidth() * fMax);
        int iRound2 = Math.round(bitmap.getHeight() * fMax);
        int iRound3 = Math.round((iA02 - iRound) / 2.0f);
        int iRound4 = Math.round((iA02 - iRound2) / 2.0f);
        Rect rect = new Rect(iRound3, iRound4, iRound + iRound3, iRound2 + iRound4);
        if (num == C0RG.A0C) {
            float f2 = f / 2.0f;
            int iRound5 = Math.round((iA02 - i) / 2.0f);
            float f3 = iRound5;
            float f4 = iRound5 + i;
            canvas.drawRoundRect(new RectF(f3, f3, f4, f4), f2, f2, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
        canvas.drawBitmap(bitmap, rectA0G, rect, paint);
        return bitmapCreateBitmap;
    }

    public static boolean A01(ShortcutManager shortcutManager, String str) {
        if (str == null) {
            return false;
        }
        for (ShortcutInfo shortcutInfo : shortcutManager.getPinnedShortcuts()) {
            if (shortcutInfo != null && str.equals(shortcutInfo.getId())) {
                return true;
            }
        }
        return false;
    }

    public int A02() {
        ActivityManager activityManager = (ActivityManager) this.A01.getSystemService("activity");
        return activityManager != null ? activityManager.getLauncherLargeIconSize() : this.A02.getDimensionPixelSize(R.dimen.app_icon_size);
    }

    public Bitmap A03(Bitmap bitmap, Integer num, String str) throws Resources.NotFoundException {
        if (bitmap == null) {
            return A00(bitmap, this, num, A02());
        }
        Context context = this.A01;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
        View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0721, (ViewGroup) null, false);
        ImageView imageView = (ImageView) viewInflate.findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b121d);
        if (imageView != null) {
            imageView.setImageDrawable(bitmapDrawable);
        }
        TextView textView = (TextView) viewInflate.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b01f0);
        if (str != null) {
            textView.setText(str);
        } else {
            textView.setVisibility(8);
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190032);
        viewInflate.measure(dimensionPixelSize, dimensionPixelSize);
        int measuredWidth = viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        viewInflate.layout(0, 0, measuredWidth, measuredHeight);
        C2D2 c2d2A03 = ((C4KU) this.A04.get()).A03(measuredWidth, measuredHeight);
        try {
            Bitmap bitmap2 = (Bitmap) c2d2A03.A09();
            viewInflate.draw(new Canvas(bitmap2));
            Bitmap bitmapCopy = bitmap2.copy(bitmap2.getConfig(), bitmap2.isMutable());
            c2d2A03.close();
            return bitmapCopy;
        } catch (Throwable th) {
            C2D2.A04(c2d2A03);
            throw th;
        }
    }

    public Bitmap A04(Drawable drawable) {
        int iA02 = A02();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iA02, iA02, Bitmap.Config.ARGB_8888);
        if (drawable != null) {
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Rect rect = new Rect(drawable.getBounds());
            drawable.setBounds(0, 0, iA02, iA02);
            drawable.draw(canvas);
            drawable.setBounds(rect);
        }
        return bitmapCreateBitmap;
    }

    public Bitmap A05(Integer num, String str) throws Resources.NotFoundException {
        Drawable drawable = this.A02.getDrawable(com.facebook.orca.R.drawable.empty_page_profile_60);
        int iA02 = A02();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iA02, iA02, Bitmap.Config.ARGB_8888);
        if (drawable != null) {
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Rect rect = new Rect(drawable.getBounds());
            drawable.setBounds(0, 0, iA02, iA02);
            drawable.draw(canvas);
            drawable.setBounds(rect);
        }
        return A03(bitmapCreateBitmap, num, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A06(Intent intent, Bitmap bitmap, Drawable drawable, Class cls, Integer num, String str, String str2, String str3, Map map, boolean z) {
        IntentSender intentSender;
        Icon iconCreateWithBitmap;
        String strA0e = str3;
        Preconditions.checkNotNull(intent, "Intent cannot be null");
        Preconditions.checkNotNull(str, "Caption cannot be null");
        if (str3 == null) {
            Preconditions.checkNotNull(intent);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(intent.getComponent());
            sbA0k.append(intent.getDataString());
            sbA0k.append(intent.getExtras());
            strA0e = AnonymousClass001.A0e(intent.getAction(), sbA0k);
        }
        Context context = this.A01;
        ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
        if (shortcutManager.isRequestPinShortcutSupported()) {
            boolean zA01 = A01(shortcutManager, strA0e);
            Integer num2 = C0RG.A0C;
            if (num != num2 || zA01) {
                if (intent.getAction() == null) {
                    intent.setAction("android.intent.action.VIEW");
                }
                ShortcutInfo.Builder builder = new ShortcutInfo.Builder(context, strA0e);
                if (bitmap != null) {
                    if (z) {
                        iconCreateWithBitmap = Icon.createWithAdaptiveBitmap(bitmap);
                    } else {
                        int iA02 = A02();
                        if (bitmap.getWidth() == iA02) {
                            boolean z2 = bitmap.getHeight() == iA02;
                            Preconditions.checkArgument(z2, "Unexpected icon size. Use getLauncherIconSize() to get the proper size of an icon");
                            if (drawable != null) {
                                Canvas canvas = new Canvas(bitmap);
                                int i = iA02 - ((int) (iA02 / 2.75f));
                                drawable.setBounds(i, i, iA02, iA02);
                                drawable.draw(canvas);
                            }
                            iconCreateWithBitmap = Icon.createWithBitmap(bitmap);
                        }
                    }
                    builder.setIcon(iconCreateWithBitmap);
                }
                builder.setShortLabel(str).setIntent(intent);
                try {
                    ShortcutInfo shortcutInfoBuild = builder.build();
                    if (str2 == null || cls == null) {
                        intentSender = null;
                    } else {
                        Intent intentCreateShortcutResultIntent = shortcutManager.createShortcutResultIntent(shortcutInfoBuild);
                        if (intentCreateShortcutResultIntent == null) {
                            return;
                        }
                        intentCreateShortcutResultIntent.setAction(str2);
                        if (map != null) {
                            Iterator itA12 = AnonymousClass001.A12(map);
                            while (itA12.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                intentCreateShortcutResultIntent.putExtra(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                            }
                        }
                        intentCreateShortcutResultIntent.putExtra("is_duplicate", zA01);
                        C072409y c072409y = new C072409y();
                        c072409y.A0C(intentCreateShortcutResultIntent);
                        ((AnonymousClass103) c072409y).A03 = new ComponentName(context, (Class<?>) cls);
                        PendingIntent pendingIntentA02 = c072409y.A02(context, 0, 134217728);
                        if (pendingIntentA02 == null) {
                            ((C133746Pz) C28231Dh.A01(context, 49494)).A01(new C152387Av(2132023194));
                            C18960nH.A0G(__redex_internal_original_name, "pending intent is null");
                            return;
                        }
                        intentSender = pendingIntentA02.getIntentSender();
                    }
                    if (num != num2) {
                        shortcutManager.requestPinShortcut(shortcutInfoBuild, intentSender);
                        return;
                    }
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    arrayListA0t.add(shortcutInfoBuild);
                    shortcutManager.updateShortcuts(arrayListA0t);
                } catch (IllegalArgumentException | IllegalStateException unused) {
                }
            }
        }
    }
}
