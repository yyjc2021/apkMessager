package com.facebook.cameracore.mediapipeline.services.uicontrol;

import com.facebook.native_bridge.NativeDataPromise;
import p000X.InterfaceC44215Ksx;
import p000X.KYE;
import p000X.R3V;
import p000X.RQI;
import p000X.RQJ;
import p000X.RQK;
import p000X.RQL;
import p000X.RQM;
import p000X.RQN;
import p000X.RTE;
import p000X.RunnableC54753RLx;
import p000X.RunnableC54754RLy;
import p000X.RunnableC54755RLz;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class UIControlServiceDelegateWrapper implements InterfaceC44215Ksx {
    public R3V mCommonDelegate;
    public String mEffectId;
    public NativeDataPromise mPromise;

    public void configurePicker(PickerConfiguration pickerConfiguration) {
        R3V r3v = this.mCommonDelegate;
        r3v.A00.post(new RQN(pickerConfiguration, r3v));
    }

    public void configureSlider(SliderConfiguration sliderConfiguration) {
        R3V r3v = this.mCommonDelegate;
        r3v.A00.post(new RQK(sliderConfiguration, r3v));
    }

    public void enterRawTextEditMode(String str, RawEditableTextListener rawEditableTextListener) {
        R3V r3v = this.mCommonDelegate;
        r3v.A00.post(new RTE(rawEditableTextListener, r3v, str));
    }

    public void enterTextEditMode(String str, boolean z, int i, int i2, NativeDataPromise nativeDataPromise) {
        this.mPromise = nativeDataPromise;
        R3V r3v = this.mCommonDelegate;
        r3v.A00.post(new KYE(r3v, this, str, i, z));
    }

    public void exitRawTextEditMode() {
        R3V r3v = this.mCommonDelegate;
        r3v.A00.post(new RunnableC54754RLy(r3v));
    }

    public void hidePicker() {
        R3V r3v = this.mCommonDelegate;
        r3v.A00.post(new RunnableC54753RLx(r3v));
    }

    public void hideSlider() {
        R3V r3v = this.mCommonDelegate;
        r3v.A00.post(new RunnableC54755RLz(r3v));
    }

    @Override // p000X.InterfaceC44215Ksx
    public void onTextEditComplete(String str) {
        NativeDataPromise nativeDataPromise = this.mPromise;
        if (nativeDataPromise != null) {
            String strTrim = str.trim();
            EditedText editedText = new EditedText();
            editedText.mText = strTrim;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            nativeDataPromise.setValue(editedText);
        }
    }

    public void setPickerSelectedIndex(int i) {
        R3V r3v = this.mCommonDelegate;
        r3v.A00.post(new RQI(r3v, i));
    }

    public void setSliderValue(float f) {
        R3V r3v = this.mCommonDelegate;
        r3v.A00.post(new RQL(r3v, f));
    }

    public void showPicker(OnPickerItemSelectedListener onPickerItemSelectedListener) {
        R3V r3v = this.mCommonDelegate;
        r3v.A00.post(new RQM(onPickerItemSelectedListener, r3v));
    }

    public void showSlider(OnAdjustableValueChangedListener onAdjustableValueChangedListener) {
        R3V r3v = this.mCommonDelegate;
        r3v.A00.post(new RQJ(onAdjustableValueChangedListener, r3v));
    }
}
