package p000X;

import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.content.res.loader.ResourcesLoader;
import android.graphics.Movie;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.facebook.resources.compat.RedexResourcesCompat;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: X.HhT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37034HhT extends Resources {
    public Resources A00;
    public InterfaceC44338Kuz A01;
    public Map A02;
    public boolean A03;

    private final CharSequence A00(Function0 function0, int i) {
        CharSequence charSequenceAWG;
        String str = (String) AbstractC93744aC.A0h(this.A02, i);
        return (str == null || (charSequenceAWG = this.A01.AWG(str)) == null) ? (CharSequence) function0.invoke() : charSequenceAWG;
    }

    @Override // android.content.res.Resources
    public void addLoaders(ResourcesLoader... resourcesLoaderArr) {
        C24750yX.A0G(resourcesLoaderArr, 0);
        this.A00.addLoaders((ResourcesLoader[]) Arrays.copyOf(resourcesLoaderArr, resourcesLoaderArr.length));
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getAnimation(int i) throws Resources.NotFoundException {
        XmlResourceParser animation = this.A00.getAnimation(i);
        C24750yX.A0C(animation);
        return animation;
    }

    @Override // android.content.res.Resources
    public boolean getBoolean(int i) {
        return this.A00.getBoolean(i);
    }

    @Override // android.content.res.Resources
    public int getColor(int i, Resources.Theme theme) {
        return this.A00.getColor(i, theme);
    }

    @Override // android.content.res.Resources
    public ColorStateList getColorStateList(int i, Resources.Theme theme) throws Resources.NotFoundException {
        ColorStateList colorStateList = this.A00.getColorStateList(i, theme);
        C24750yX.A0C(colorStateList);
        return colorStateList;
    }

    @Override // android.content.res.Resources
    public Configuration getConfiguration() {
        Configuration configuration = this.A00.getConfiguration();
        C24750yX.A0C(configuration);
        return configuration;
    }

    @Override // android.content.res.Resources
    public float getDimension(int i) {
        return this.A00.getDimension(i);
    }

    @Override // android.content.res.Resources
    public int getDimensionPixelOffset(int i) {
        return this.A00.getDimensionPixelOffset(i);
    }

    @Override // android.content.res.Resources
    public int getDimensionPixelSize(int i) {
        return this.A00.getDimensionPixelSize(i);
    }

    @Override // android.content.res.Resources
    public DisplayMetrics getDisplayMetrics() {
        DisplayMetrics displayMetrics = this.A00.getDisplayMetrics();
        C24750yX.A0C(displayMetrics);
        return displayMetrics;
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i, Resources.Theme theme) throws Resources.NotFoundException {
        Drawable drawable = this.A00.getDrawable(i, theme);
        C24750yX.A0C(drawable);
        return drawable;
    }

    @Override // android.content.res.Resources
    public Drawable getDrawableForDensity(int i, int i2, Resources.Theme theme) {
        return this.A00.getDrawableForDensity(i, i2, theme);
    }

    @Override // android.content.res.Resources
    public float getFloat(int i) {
        return this.A00.getFloat(i);
    }

    @Override // android.content.res.Resources
    public Typeface getFont(int i) throws Resources.NotFoundException {
        Typeface font = this.A00.getFont(i);
        C24750yX.A0C(font);
        return font;
    }

    @Override // android.content.res.Resources
    public float getFraction(int i, int i2, int i3) {
        return this.A00.getFraction(i, i2, i3);
    }

    @Override // android.content.res.Resources
    public int getIdentifier(String str, String str2, String str3) {
        return RedexResourcesCompat.getIdentifier(this.A00, str, str2, str3);
    }

    @Override // android.content.res.Resources
    public int[] getIntArray(int i) throws Resources.NotFoundException {
        int[] intArray = this.A00.getIntArray(i);
        C24750yX.A0C(intArray);
        return intArray;
    }

    @Override // android.content.res.Resources
    public int getInteger(int i) {
        return this.A00.getInteger(i);
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getLayout(int i) throws Resources.NotFoundException {
        XmlResourceParser layout = this.A00.getLayout(i);
        C24750yX.A0C(layout);
        return layout;
    }

    @Override // android.content.res.Resources
    public Movie getMovie(int i) throws Resources.NotFoundException {
        Movie movie = this.A00.getMovie(i);
        C24750yX.A0C(movie);
        return movie;
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int i, int i2, Object... objArr) throws Resources.NotFoundException {
        C24750yX.A0G(objArr, 2);
        String quantityString = this.A00.getQuantityString(i, i2, Arrays.copyOf(objArr, objArr.length));
        C24750yX.A0C(quantityString);
        return quantityString;
    }

    @Override // android.content.res.Resources
    public CharSequence getQuantityText(int i, int i2) throws Resources.NotFoundException {
        CharSequence quantityText = this.A00.getQuantityText(i, i2);
        C24750yX.A0C(quantityText);
        return quantityText;
    }

    @Override // android.content.res.Resources
    public String getResourceEntryName(int i) throws Resources.NotFoundException {
        String resourceEntryName = this.A00.getResourceEntryName(i);
        C24750yX.A0C(resourceEntryName);
        return resourceEntryName;
    }

    @Override // android.content.res.Resources
    public String getResourceName(int i) throws Resources.NotFoundException {
        String resourceName = this.A00.getResourceName(i);
        C24750yX.A0C(resourceName);
        return resourceName;
    }

    @Override // android.content.res.Resources
    public String getResourcePackageName(int i) throws Resources.NotFoundException {
        String resourcePackageName = this.A00.getResourcePackageName(i);
        C24750yX.A0C(resourcePackageName);
        return resourcePackageName;
    }

    @Override // android.content.res.Resources
    public String getResourceTypeName(int i) throws Resources.NotFoundException {
        String resourceTypeName = this.A00.getResourceTypeName(i);
        C24750yX.A0C(resourceTypeName);
        return resourceTypeName;
    }

    @Override // android.content.res.Resources
    public String getString(int i, Object... objArr) throws Resources.NotFoundException {
        C24750yX.A0G(objArr, 1);
        String string = this.A00.getString(i, Arrays.copyOf(objArr, objArr.length));
        C24750yX.A0C(string);
        return string;
    }

    @Override // android.content.res.Resources
    public String[] getStringArray(int i) throws Resources.NotFoundException {
        String[] stringArray = this.A00.getStringArray(i);
        C24750yX.A0C(stringArray);
        return stringArray;
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int i, CharSequence charSequence) {
        return A00(new C22500Ame(i, 15, charSequence, this), i);
    }

    @Override // android.content.res.Resources
    public CharSequence[] getTextArray(int i) throws Resources.NotFoundException {
        CharSequence[] textArray = this.A00.getTextArray(i);
        C24750yX.A0C(textArray);
        return textArray;
    }

    @Override // android.content.res.Resources
    public void getValue(int i, TypedValue typedValue, boolean z) throws Resources.NotFoundException {
        this.A00.getValue(i, typedValue, z);
    }

    @Override // android.content.res.Resources
    public void getValueForDensity(int i, int i2, TypedValue typedValue, boolean z) throws Resources.NotFoundException {
        this.A00.getValueForDensity(i, i2, typedValue, z);
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getXml(int i) throws Resources.NotFoundException {
        XmlResourceParser xml = this.A00.getXml(i);
        C24750yX.A0C(xml);
        return xml;
    }

    @Override // android.content.res.Resources
    public TypedArray obtainAttributes(AttributeSet attributeSet, int[] iArr) {
        TypedArray typedArrayObtainAttributes = this.A00.obtainAttributes(attributeSet, iArr);
        C24750yX.A0C(typedArrayObtainAttributes);
        return typedArrayObtainAttributes;
    }

    @Override // android.content.res.Resources
    public TypedArray obtainTypedArray(int i) throws Resources.NotFoundException {
        TypedArray typedArrayObtainTypedArray = this.A00.obtainTypedArray(i);
        C24750yX.A0C(typedArrayObtainTypedArray);
        return typedArrayObtainTypedArray;
    }

    @Override // android.content.res.Resources
    public InputStream openRawResource(int i, TypedValue typedValue) throws Resources.NotFoundException {
        InputStream inputStreamOpenRawResource = this.A00.openRawResource(i, typedValue);
        C24750yX.A0C(inputStreamOpenRawResource);
        return inputStreamOpenRawResource;
    }

    @Override // android.content.res.Resources
    public AssetFileDescriptor openRawResourceFd(int i) throws Resources.NotFoundException {
        AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.A00.openRawResourceFd(i);
        C24750yX.A0C(assetFileDescriptorOpenRawResourceFd);
        return assetFileDescriptorOpenRawResourceFd;
    }

    @Override // android.content.res.Resources
    public void parseBundleExtra(String str, AttributeSet attributeSet, Bundle bundle) throws XmlPullParserException {
        this.A00.parseBundleExtra(str, attributeSet, bundle);
    }

    @Override // android.content.res.Resources
    public void parseBundleExtras(XmlResourceParser xmlResourceParser, Bundle bundle) throws XmlPullParserException, IOException {
        this.A00.parseBundleExtras(xmlResourceParser, bundle);
    }

    @Override // android.content.res.Resources
    public void removeLoaders(ResourcesLoader... resourcesLoaderArr) {
        C24750yX.A0G(resourcesLoaderArr, 0);
        this.A00.removeLoaders((ResourcesLoader[]) Arrays.copyOf(resourcesLoaderArr, resourcesLoaderArr.length));
    }

    @Override // android.content.res.Resources
    public void updateConfiguration(Configuration configuration, DisplayMetrics displayMetrics) {
        try {
            this.A00.updateConfiguration(configuration, displayMetrics);
            this.A03 = true;
        } catch (NullPointerException unused) {
            AnonymousClass001.A09().post(new RunnableC43075KWx(configuration, displayMetrics, this));
        }
    }

    @Override // android.content.res.Resources
    public int getColor(int i) {
        return this.A00.getColor(i);
    }

    @Override // android.content.res.Resources
    public ColorStateList getColorStateList(int i) throws Resources.NotFoundException {
        ColorStateList colorStateList = this.A00.getColorStateList(i);
        C24750yX.A0C(colorStateList);
        return colorStateList;
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Drawable drawable = this.A00.getDrawable(i);
        C24750yX.A0C(drawable);
        return drawable;
    }

    @Override // android.content.res.Resources
    public Drawable getDrawableForDensity(int i, int i2) {
        return this.A00.getDrawableForDensity(i, i2);
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int i, int i2) throws Resources.NotFoundException {
        String quantityString = this.A00.getQuantityString(i, i2);
        C24750yX.A0C(quantityString);
        return quantityString;
    }

    @Override // android.content.res.Resources
    public String getString(int i) {
        return A00(new C22457Alx(i, 21, this), i).toString();
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int i) {
        return A00(new C22457Alx(i, 22, this), i);
    }

    @Override // android.content.res.Resources
    public void getValue(String str, TypedValue typedValue, boolean z) throws Resources.NotFoundException {
        this.A00.getValue(str, typedValue, z);
    }

    @Override // android.content.res.Resources
    public InputStream openRawResource(int i) throws Resources.NotFoundException {
        InputStream inputStreamOpenRawResource = this.A00.openRawResource(i);
        C24750yX.A0C(inputStreamOpenRawResource);
        return inputStreamOpenRawResource;
    }
}
