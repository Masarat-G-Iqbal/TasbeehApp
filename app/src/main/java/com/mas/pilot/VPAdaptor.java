package com.mas.pilot;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class VPAdaptor extends FragmentStateAdapter {
    public VPAdaptor(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int Pos){
        switch (Pos) {
            case 0: return new Home();
            case 1: return new Note();
            case 2: return new Settings();
            default: return new Home();

        }
    }
    public int getItemCount(){
        return 3;
    }
}
